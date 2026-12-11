package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class qx9 extends VoIPService.ProxyVideoSink {
    public final tx9 a;

    public qx9(tx9 tx9Var) {
        this.a = tx9Var;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            am.f3(new mw9(this, (byte) 1));
        }
    }
}
