package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class pw9 implements VideoSink {
    public volatile oj8 a;
    public volatile isc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final ta9 f = new ta9(this, (byte) 26);
    public final sw9 h;

    public pw9(sw9 sw9Var) {
        this.h = sw9Var;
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
            ol.d3(this.f);
        }
        oj8 oj8Var = this.a;
        isc iscVar = this.b;
        if (oj8Var != null) {
            oj8Var.onFrame(videoFrame);
        }
        if (iscVar != null) {
            iscVar.onFrame(videoFrame);
        }
    }
}
