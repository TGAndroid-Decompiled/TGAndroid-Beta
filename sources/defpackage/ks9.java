package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class ks9 extends VoIPService.ProxyVideoSink {
    public final ns9 a;

    public ks9(ns9 ns9Var) {
        this.a = ns9Var;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            gl.d3(new d89(this, (byte) 19));
        }
    }
}
