package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class ez9 implements VideoSink {
    public volatile lm8 a;
    public volatile xuc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final ku9 f = new ku9(this, (byte) 7);
    public final hz9 h;

    public ez9(hz9 hz9Var) {
        this.h = hz9Var;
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
        lm8 lm8Var = this.a;
        xuc xucVar = this.b;
        if (lm8Var != null) {
            lm8Var.onFrame(videoFrame);
        }
        if (xucVar != null) {
            xucVar.onFrame(videoFrame);
        }
    }
}
