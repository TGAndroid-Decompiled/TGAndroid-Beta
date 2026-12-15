package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class e0a implements VideoSink {
    public volatile fn8 a;
    public volatile swc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final jv9 f = new jv9(this, (byte) 8);
    public final h0a h;

    public e0a(h0a h0aVar) {
        this.h = h0aVar;
    }

    public final boolean a(long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.e < j) {
            if (elapsedRealtime - j >= 700) {
                return false;
            }
            return true;
        } else if (elapsedRealtime - this.e >= 5000) {
            return false;
        } else {
            return true;
        }
    }

    @Override
    public final void onFrame(VideoFrame videoFrame) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.e > 5000) {
            z = true;
        } else {
            z = false;
        }
        this.e = elapsedRealtime;
        int rotatedWidth = videoFrame.getRotatedWidth();
        int rotatedHeight = videoFrame.getRotatedHeight();
        if (rotatedWidth != this.c || rotatedHeight != this.d || z) {
            this.c = rotatedWidth;
            this.d = rotatedHeight;
            bm.f3(this.f);
        }
        fn8 fn8Var = this.a;
        swc swcVar = this.b;
        if (fn8Var != null) {
            fn8Var.onFrame(videoFrame);
        }
        if (swcVar != null) {
            swcVar.onFrame(videoFrame);
        }
    }
}
