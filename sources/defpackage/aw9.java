package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class aw9 implements VideoSink {
    public volatile zi8 a;
    public volatile orc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final v89 f = new v89(this, (byte) 27);
    public final dw9 h;

    public aw9(dw9 dw9Var) {
        this.h = dw9Var;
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
            gl.d3(this.f);
        }
        zi8 zi8Var = this.a;
        orc orcVar = this.b;
        if (zi8Var != null) {
            zi8Var.onFrame(videoFrame);
        }
        if (orcVar != null) {
            orcVar.onFrame(videoFrame);
        }
    }
}
