package defpackage;

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class db1 implements VideoSink {
    public final byte a;
    public final ViewGroup b;

    public db1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void onFrame(VideoFrame videoFrame) {
        boolean z;
        switch (this.a) {
            case 0:
                if (SystemClock.elapsedRealtime() - ((eb1) this.b).r > 1000) {
                    z = true;
                } else {
                    z = false;
                }
                ((eb1) this.b).r = SystemClock.elapsedRealtime();
                ((eb1) this.b).s = videoFrame.getRotatedWidth();
                ((eb1) this.b).w = videoFrame.getRotatedHeight();
                ((eb1) this.b).b.d.onFrame(videoFrame);
                if (z && !((eb1) this.b).x) {
                    ((eb1) this.b).x = true;
                    nm.h3(((eb1) this.b).y);
                    return;
                }
                return;
            default:
                ((zh5) this.b).s = SystemClock.elapsedRealtime();
                ((zh5) this.b).w = videoFrame.getRotatedWidth();
                ((zh5) this.b).x = videoFrame.getRotatedHeight();
                jjf jjfVar = ((zh5) this.b).c;
                if (jjfVar != null) {
                    jjfVar.d.onFrame(videoFrame);
                    return;
                }
                return;
        }
    }
}
