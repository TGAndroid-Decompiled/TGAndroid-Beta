package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class e1a implements VideoSink {
    public volatile no8 a;
    public volatile dnf b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final um9 f = new um9(this, (byte) 20);
    public final h1a h;

    public e1a(h1a h1aVar) {
        this.h = h1aVar;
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
        no8 no8Var = this.a;
        dnf dnfVar = this.b;
        if (no8Var != null) {
            no8Var.onFrame(videoFrame);
        }
        if (dnfVar != null) {
            dnfVar.onFrame(videoFrame);
        }
    }
}
