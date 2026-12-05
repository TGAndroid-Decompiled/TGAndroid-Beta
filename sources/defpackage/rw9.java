package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class rw9 extends VoIPService.ProxyVideoSink {
    public final uw9 a;

    public rw9(uw9 uw9Var) {
        this.a = uw9Var;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            pl.e3(new l79(this, (byte) 27));
        }
    }
}
