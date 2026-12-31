package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class fv9 implements VideoSink {
    public volatile tj8 a;
    public volatile gvf b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final jj9 f = new jj9(this, (byte) 17);
    public final iv9 h;

    public fv9(iv9 iv9Var) {
        this.h = iv9Var;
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
            pm.h3(this.f);
        }
        tj8 tj8Var = this.a;
        gvf gvfVar = this.b;
        if (tj8Var != null) {
            tj8Var.onFrame(videoFrame);
        }
        if (gvfVar != null) {
            gvfVar.onFrame(videoFrame);
        }
    }
}
