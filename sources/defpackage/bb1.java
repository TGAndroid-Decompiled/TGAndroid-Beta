package defpackage;

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class bb1 implements VideoSink {
    public final byte a;
    public final ViewGroup b;

    public bb1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void onFrame(VideoFrame videoFrame) {
        boolean z;
        switch (this.a) {
            case 0:
                if (SystemClock.elapsedRealtime() - ((cb1) this.b).r > 1000) {
                    z = true;
                } else {
                    z = false;
                }
                ((cb1) this.b).r = SystemClock.elapsedRealtime();
                ((cb1) this.b).s = videoFrame.getRotatedWidth();
                ((cb1) this.b).w = videoFrame.getRotatedHeight();
                ((cb1) this.b).b.d.onFrame(videoFrame);
                if (z && !((cb1) this.b).x) {
                    ((cb1) this.b).x = true;
                    bm.f3(((cb1) this.b).y);
                    return;
                }
                return;
            default:
                ((oh5) this.b).s = SystemClock.elapsedRealtime();
                ((oh5) this.b).w = videoFrame.getRotatedWidth();
                ((oh5) this.b).x = videoFrame.getRotatedHeight();
                vwc vwcVar = ((oh5) this.b).c;
                if (vwcVar != null) {
                    vwcVar.d.onFrame(videoFrame);
                    return;
                }
                return;
        }
    }
}
