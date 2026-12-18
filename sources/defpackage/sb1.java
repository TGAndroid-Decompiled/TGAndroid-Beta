package defpackage;

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class sb1 implements VideoSink {
    public final byte a;
    public final ViewGroup b;

    public sb1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void onFrame(VideoFrame videoFrame) {
        boolean z;
        switch (this.a) {
            case 0:
                if (SystemClock.elapsedRealtime() - ((tb1) this.b).r > 1000) {
                    z = true;
                } else {
                    z = false;
                }
                ((tb1) this.b).r = SystemClock.elapsedRealtime();
                ((tb1) this.b).s = videoFrame.getRotatedWidth();
                ((tb1) this.b).w = videoFrame.getRotatedHeight();
                ((tb1) this.b).b.d.onFrame(videoFrame);
                if (z && !((tb1) this.b).x) {
                    ((tb1) this.b).x = true;
                    cm.f3(((tb1) this.b).y);
                    return;
                }
                return;
            default:
                ((hm5) this.b).s = SystemClock.elapsedRealtime();
                ((hm5) this.b).w = videoFrame.getRotatedWidth();
                ((hm5) this.b).x = videoFrame.getRotatedHeight();
                e7d e7dVar = ((hm5) this.b).c;
                if (e7dVar != null) {
                    e7dVar.d.onFrame(videoFrame);
                    return;
                }
                return;
        }
    }
}
