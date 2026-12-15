package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class a0a implements VideoSink {
    public volatile bn8 a;
    public volatile hwc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final fv9 f = new fv9(this, (byte) 8);
    public final d0a h;

    public a0a(d0a d0aVar) {
        this.h = d0aVar;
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
        bn8 bn8Var = this.a;
        hwc hwcVar = this.b;
        if (bn8Var != null) {
            bn8Var.onFrame(videoFrame);
        }
        if (hwcVar != null) {
            hwcVar.onFrame(videoFrame);
        }
    }
}
