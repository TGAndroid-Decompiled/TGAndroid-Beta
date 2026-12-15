package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class g0a implements VideoSink {
    public volatile hn8 a;
    public volatile uwc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final du9 f = new du9(this, (byte) 9);
    public final j0a h;

    public g0a(j0a j0aVar) {
        this.h = j0aVar;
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
        hn8 hn8Var = this.a;
        uwc uwcVar = this.b;
        if (hn8Var != null) {
            hn8Var.onFrame(videoFrame);
        }
        if (uwcVar != null) {
            uwcVar.onFrame(videoFrame);
        }
    }
}
