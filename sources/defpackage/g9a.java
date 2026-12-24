package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class g9a implements VideoSink {
    public volatile jv8 a;
    public volatile p9d b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final hy9 f = new hy9(this, (byte) 15);
    public final j9a h;

    public g9a(j9a j9aVar) {
        this.h = j9aVar;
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
            cn.g3(this.f);
        }
        jv8 jv8Var = this.a;
        p9d p9dVar = this.b;
        if (jv8Var != null) {
            jv8Var.onFrame(videoFrame);
        }
        if (p9dVar != null) {
            p9dVar.onFrame(videoFrame);
        }
    }
}
