package defpackage;

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class pc1 implements VideoSink {
    public final byte a;
    public final ViewGroup b;

    public pc1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void onFrame(VideoFrame videoFrame) {
        boolean z;
        switch (this.a) {
            case 0:
                if (SystemClock.elapsedRealtime() - ((qc1) this.b).r > 1000) {
                    z = true;
                } else {
                    z = false;
                }
                ((qc1) this.b).r = SystemClock.elapsedRealtime();
                ((qc1) this.b).s = videoFrame.getRotatedWidth();
                ((qc1) this.b).w = videoFrame.getRotatedHeight();
                ((qc1) this.b).b.d.onFrame(videoFrame);
                if (z && !((qc1) this.b).x) {
                    ((qc1) this.b).x = true;
                    cn.g3(((qc1) this.b).y);
                    return;
                }
                return;
            default:
                ((kn5) this.b).s = SystemClock.elapsedRealtime();
                ((kn5) this.b).w = videoFrame.getRotatedWidth();
                ((kn5) this.b).x = videoFrame.getRotatedHeight();
                f8d f8dVar = ((kn5) this.b).c;
                if (f8dVar != null) {
                    f8dVar.d.onFrame(videoFrame);
                    return;
                }
                return;
        }
    }
}
