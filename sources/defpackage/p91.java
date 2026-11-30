package defpackage;

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class p91 implements VideoSink {
    public final byte a;
    public final ViewGroup b;

    public p91(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void onFrame(VideoFrame videoFrame) {
        boolean z;
        switch (this.a) {
            case 0:
                if (SystemClock.elapsedRealtime() - ((q91) this.b).r > 1000) {
                    z = true;
                } else {
                    z = false;
                }
                ((q91) this.b).r = SystemClock.elapsedRealtime();
                ((q91) this.b).s = videoFrame.getRotatedWidth();
                ((q91) this.b).w = videoFrame.getRotatedHeight();
                ((q91) this.b).b.d.onFrame(videoFrame);
                if (z && !((q91) this.b).x) {
                    ((q91) this.b).x = true;
                    hl.d3(((q91) this.b).y);
                    return;
                }
                return;
            default:
                ((dd5) this.b).s = SystemClock.elapsedRealtime();
                ((dd5) this.b).w = videoFrame.getRotatedWidth();
                ((dd5) this.b).x = videoFrame.getRotatedHeight();
                kqc kqcVar = ((dd5) this.b).c;
                if (kqcVar != null) {
                    kqcVar.d.onFrame(videoFrame);
                    return;
                }
                return;
        }
    }
}
