package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class qu9 extends VoIPService.ProxyVideoSink {
    public final tu9 a;

    public qu9(tu9 tu9Var) {
        this.a = tu9Var;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            gl.d3(new r89(this, (byte) 23));
        }
    }
}
