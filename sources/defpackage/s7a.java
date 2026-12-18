package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class s7a implements VideoSink {
    public volatile xt8 a;
    public volatile d7d b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final w0a f = new w0a(this, (byte) 10);
    public final v7a h;

    public s7a(v7a v7aVar) {
        this.h = v7aVar;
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
            cm.f3(this.f);
        }
        xt8 xt8Var = this.a;
        d7d d7dVar = this.b;
        if (xt8Var != null) {
            xt8Var.onFrame(videoFrame);
        }
        if (d7dVar != null) {
            d7dVar.onFrame(videoFrame);
        }
    }
}
