package defpackage;

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class lc1 implements VideoSink {
    public final byte a;
    public final ViewGroup b;

    public lc1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void onFrame(VideoFrame videoFrame) {
        boolean z;
        switch (this.a) {
            case 0:
                if (SystemClock.elapsedRealtime() - ((mc1) this.b).r > 1000) {
                    z = true;
                } else {
                    z = false;
                }
                ((mc1) this.b).r = SystemClock.elapsedRealtime();
                ((mc1) this.b).s = videoFrame.getRotatedWidth();
                ((mc1) this.b).w = videoFrame.getRotatedHeight();
                ((mc1) this.b).b.d.onFrame(videoFrame);
                if (z && !((mc1) this.b).x) {
                    ((mc1) this.b).x = true;
                    an.h3(((mc1) this.b).y);
                    return;
                }
                return;
            default:
                ((fn5) this.b).s = SystemClock.elapsedRealtime();
                ((fn5) this.b).w = videoFrame.getRotatedWidth();
                ((fn5) this.b).x = videoFrame.getRotatedHeight();
                xse xseVar = ((fn5) this.b).c;
                if (xseVar != null) {
                    xseVar.d.onFrame(videoFrame);
                    return;
                }
                return;
        }
    }
}
