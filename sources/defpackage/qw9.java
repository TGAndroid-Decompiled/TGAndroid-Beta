package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class qw9 implements VideoSink {
    public volatile pj8 a;
    public volatile jsc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final n99 f = new n99(this, (byte) 27);
    public final tw9 h;

    public qw9(tw9 tw9Var) {
        this.h = tw9Var;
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
            pl.e3(this.f);
        }
        pj8 pj8Var = this.a;
        jsc jscVar = this.b;
        if (pj8Var != null) {
            pj8Var.onFrame(videoFrame);
        }
        if (jscVar != null) {
            jscVar.onFrame(videoFrame);
        }
    }
}
