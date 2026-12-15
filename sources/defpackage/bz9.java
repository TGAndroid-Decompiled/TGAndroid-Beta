package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class bz9 extends VoIPService.ProxyVideoSink {
    public final ez9 a;

    public bz9(ez9 ez9Var) {
        this.a = ez9Var;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            bm.f3(new du9(this, (byte) 5));
        }
    }
}
