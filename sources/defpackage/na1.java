package defpackage;

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class na1 implements VideoSink {
    public final byte a;
    public final ViewGroup b;

    public na1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void onFrame(VideoFrame videoFrame) {
        boolean z;
        switch (this.a) {
            case 0:
                if (SystemClock.elapsedRealtime() - ((oa1) this.b).r > 1000) {
                    z = true;
                } else {
                    z = false;
                }
                ((oa1) this.b).r = SystemClock.elapsedRealtime();
                ((oa1) this.b).s = videoFrame.getRotatedWidth();
                ((oa1) this.b).w = videoFrame.getRotatedHeight();
                ((oa1) this.b).b.d.onFrame(videoFrame);
                if (z && !((oa1) this.b).x) {
                    ((oa1) this.b).x = true;
                    ol.d3(((oa1) this.b).y);
                    return;
                }
                return;
            default:
                ((ve5) this.b).s = SystemClock.elapsedRealtime();
                ((ve5) this.b).w = videoFrame.getRotatedWidth();
                ((ve5) this.b).x = videoFrame.getRotatedHeight();
                jsc jscVar = ((ve5) this.b).c;
                if (jscVar != null) {
                    jscVar.d.onFrame(videoFrame);
                    return;
                }
                return;
        }
    }
}
