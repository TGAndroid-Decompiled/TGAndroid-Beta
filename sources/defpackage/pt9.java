package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class pt9 implements VideoSink {
    public volatile mg8 a;
    public volatile zoc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final d89 f = new d89(this, (byte) 23);
    public final st9 h;

    public pt9(st9 st9Var) {
        this.h = st9Var;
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
        mg8 mg8Var = this.a;
        zoc zocVar = this.b;
        if (mg8Var != null) {
            mg8Var.onFrame(videoFrame);
        }
        if (zocVar != null) {
            zocVar.onFrame(videoFrame);
        }
    }
}
