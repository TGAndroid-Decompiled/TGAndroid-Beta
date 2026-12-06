package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class jy9 implements VideoSink {
    public volatile el8 a;
    public volatile fuc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final lx9 f = new lx9(this, (byte) 1);
    public final my9 h;

    public jy9(my9 my9Var) {
        this.h = my9Var;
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
            ul.e3(this.f);
        }
        el8 el8Var = this.a;
        fuc fucVar = this.b;
        if (el8Var != null) {
            el8Var.onFrame(videoFrame);
        }
        if (fucVar != null) {
            fucVar.onFrame(videoFrame);
        }
    }
}
