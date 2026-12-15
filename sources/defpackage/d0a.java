package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class d0a implements VideoSink {
    public volatile en8 a;
    public volatile pwc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final iv9 f = new iv9(this, (byte) 8);
    public final g0a h;

    public d0a(g0a g0aVar) {
        this.h = g0aVar;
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
        en8 en8Var = this.a;
        pwc pwcVar = this.b;
        if (en8Var != null) {
            en8Var.onFrame(videoFrame);
        }
        if (pwcVar != null) {
            pwcVar.onFrame(videoFrame);
        }
    }
}
