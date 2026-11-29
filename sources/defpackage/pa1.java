package defpackage;

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class pa1 implements VideoSink {
    public final byte a;
    public final ViewGroup b;

    public pa1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void onFrame(VideoFrame videoFrame) {
        boolean z;
        switch (this.a) {
            case 0:
                if (SystemClock.elapsedRealtime() - ((qa1) this.b).r > 1000) {
                    z = true;
                } else {
                    z = false;
                }
                ((qa1) this.b).r = SystemClock.elapsedRealtime();
                ((qa1) this.b).s = videoFrame.getRotatedWidth();
                ((qa1) this.b).w = videoFrame.getRotatedHeight();
                ((qa1) this.b).b.d.onFrame(videoFrame);
                if (z && !((qa1) this.b).x) {
                    ((qa1) this.b).x = true;
                    hm.c3(((qa1) this.b).y);
                    return;
                }
                return;
            default:
                ((vc5) this.b).s = SystemClock.elapsedRealtime();
                ((vc5) this.b).w = videoFrame.getRotatedWidth();
                ((vc5) this.b).x = videoFrame.getRotatedHeight();
                kpc kpcVar = ((vc5) this.b).c;
                if (kpcVar != null) {
                    kpcVar.d.onFrame(videoFrame);
                    return;
                }
                return;
        }
    }
}
