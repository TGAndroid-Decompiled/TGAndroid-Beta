package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class cx9 extends VoIPService.ProxyVideoSink {
    public final fx9 a;

    public cx9(fx9 fx9Var) {
        this.a = fx9Var;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            ul.e3(new u79(this, (byte) 27));
        }
    }
}
