package defpackage;

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class ba1 implements VideoSink {
    public final byte a;
    public final ViewGroup b;

    public ba1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void onFrame(VideoFrame videoFrame) {
        boolean z;
        switch (this.a) {
            case 0:
                if (SystemClock.elapsedRealtime() - ((ca1) this.b).r > 1000) {
                    z = true;
                } else {
                    z = false;
                }
                ((ca1) this.b).r = SystemClock.elapsedRealtime();
                ((ca1) this.b).s = videoFrame.getRotatedWidth();
                ((ca1) this.b).w = videoFrame.getRotatedHeight();
                ((ca1) this.b).b.d.onFrame(videoFrame);
                if (z && !((ca1) this.b).x) {
                    ((ca1) this.b).x = true;
                    gl.d3(((ca1) this.b).y);
                    return;
                }
                return;
            default:
                ((be5) this.b).s = SystemClock.elapsedRealtime();
                ((be5) this.b).w = videoFrame.getRotatedWidth();
                ((be5) this.b).x = videoFrame.getRotatedHeight();
                krc krcVar = ((be5) this.b).c;
                if (krcVar != null) {
                    krcVar.d.onFrame(videoFrame);
                    return;
                }
                return;
        }
    }
}
