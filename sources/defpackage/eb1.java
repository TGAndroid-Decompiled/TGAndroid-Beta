package defpackage;

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class eb1 implements VideoSink {
    public final byte a;
    public final ViewGroup b;

    public eb1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void onFrame(VideoFrame videoFrame) {
        boolean z;
        switch (this.a) {
            case 0:
                if (SystemClock.elapsedRealtime() - ((fb1) this.b).r > 1000) {
                    z = true;
                } else {
                    z = false;
                }
                ((fb1) this.b).r = SystemClock.elapsedRealtime();
                ((fb1) this.b).s = videoFrame.getRotatedWidth();
                ((fb1) this.b).w = videoFrame.getRotatedHeight();
                ((fb1) this.b).b.d.onFrame(videoFrame);
                if (z && !((fb1) this.b).x) {
                    ((fb1) this.b).x = true;
                    nm.h3(((fb1) this.b).y);
                    return;
                }
                return;
            default:
                ((bi5) this.b).s = SystemClock.elapsedRealtime();
                ((bi5) this.b).w = videoFrame.getRotatedWidth();
                ((bi5) this.b).x = videoFrame.getRotatedHeight();
                enf enfVar = ((bi5) this.b).c;
                if (enfVar != null) {
                    enfVar.d.onFrame(videoFrame);
                    return;
                }
                return;
        }
    }
}
