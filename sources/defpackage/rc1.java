package defpackage;

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class rc1 implements VideoSink {
    public final byte a;
    public final ViewGroup b;

    public rc1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void onFrame(VideoFrame videoFrame) {
        boolean z;
        switch (this.a) {
            case 0:
                if (SystemClock.elapsedRealtime() - ((sc1) this.b).r > 1000) {
                    z = true;
                } else {
                    z = false;
                }
                ((sc1) this.b).r = SystemClock.elapsedRealtime();
                ((sc1) this.b).s = videoFrame.getRotatedWidth();
                ((sc1) this.b).w = videoFrame.getRotatedHeight();
                ((sc1) this.b).b.d.onFrame(videoFrame);
                if (z && !((sc1) this.b).x) {
                    ((sc1) this.b).x = true;
                    cn.g3(((sc1) this.b).y);
                    return;
                }
                return;
            default:
                ((on5) this.b).s = SystemClock.elapsedRealtime();
                ((on5) this.b).w = videoFrame.getRotatedWidth();
                ((on5) this.b).x = videoFrame.getRotatedHeight();
                r9d r9dVar = ((on5) this.b).c;
                if (r9dVar != null) {
                    r9dVar.d.onFrame(videoFrame);
                    return;
                }
                return;
        }
    }
}
