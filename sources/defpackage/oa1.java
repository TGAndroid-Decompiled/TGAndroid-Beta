package defpackage;

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class oa1 implements VideoSink {
    public final byte a;
    public final ViewGroup b;

    public oa1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void onFrame(VideoFrame videoFrame) {
        boolean z;
        switch (this.a) {
            case 0:
                if (SystemClock.elapsedRealtime() - ((pa1) this.b).r > 1000) {
                    z = true;
                } else {
                    z = false;
                }
                ((pa1) this.b).r = SystemClock.elapsedRealtime();
                ((pa1) this.b).s = videoFrame.getRotatedWidth();
                ((pa1) this.b).w = videoFrame.getRotatedHeight();
                ((pa1) this.b).b.d.onFrame(videoFrame);
                if (z && !((pa1) this.b).x) {
                    ((pa1) this.b).x = true;
                    pl.e3(((pa1) this.b).y);
                    return;
                }
                return;
            default:
                ((xe5) this.b).s = SystemClock.elapsedRealtime();
                ((xe5) this.b).w = videoFrame.getRotatedWidth();
                ((xe5) this.b).x = videoFrame.getRotatedHeight();
                ksc kscVar = ((xe5) this.b).c;
                if (kscVar != null) {
                    kscVar.d.onFrame(videoFrame);
                    return;
                }
                return;
        }
    }
}
