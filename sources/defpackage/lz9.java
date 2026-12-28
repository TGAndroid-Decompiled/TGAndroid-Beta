package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class lz9 implements VideoSink {
    public volatile vm8 a;
    public volatile ijf b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final vm9 f = new vm9(this, (byte) 18);
    public final oz9 h;

    public lz9(oz9 oz9Var) {
        this.h = oz9Var;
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
            nm.h3(this.f);
        }
        vm8 vm8Var = this.a;
        ijf ijfVar = this.b;
        if (vm8Var != null) {
            vm8Var.onFrame(videoFrame);
        }
        if (ijfVar != null) {
            ijfVar.onFrame(videoFrame);
        }
    }
}
