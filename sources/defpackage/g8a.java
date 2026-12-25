package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class g8a implements VideoSink {
    public volatile ju8 a;
    public volatile d8d b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final ov9 f = new ov9(this, (byte) 17);
    public final j8a h;

    public g8a(j8a j8aVar) {
        this.h = j8aVar;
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
        ju8 ju8Var = this.a;
        d8d d8dVar = this.b;
        if (ju8Var != null) {
            ju8Var.onFrame(videoFrame);
        }
        if (d8dVar != null) {
            d8dVar.onFrame(videoFrame);
        }
    }
}
