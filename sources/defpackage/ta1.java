package defpackage;

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class ta1 implements VideoSink {
    public final byte a;
    public final ViewGroup b;

    public ta1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void onFrame(VideoFrame videoFrame) {
        boolean z;
        switch (this.a) {
            case 0:
                if (SystemClock.elapsedRealtime() - ((ua1) this.b).r > 1000) {
                    z = true;
                } else {
                    z = false;
                }
                ((ua1) this.b).r = SystemClock.elapsedRealtime();
                ((ua1) this.b).s = videoFrame.getRotatedWidth();
                ((ua1) this.b).w = videoFrame.getRotatedHeight();
                ((ua1) this.b).b.d.onFrame(videoFrame);
                if (z && !((ua1) this.b).x) {
                    ((ua1) this.b).x = true;
                    ul.e3(((ua1) this.b).y);
                    return;
                }
                return;
            default:
                ((kf5) this.b).s = SystemClock.elapsedRealtime();
                ((kf5) this.b).w = videoFrame.getRotatedWidth();
                ((kf5) this.b).x = videoFrame.getRotatedHeight();
                guc gucVar = ((kf5) this.b).c;
                if (gucVar != null) {
                    gucVar.d.onFrame(videoFrame);
                    return;
                }
                return;
        }
    }
}
