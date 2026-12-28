package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class ly9 extends VoIPService.ProxyVideoSink {
    public final ny9 a;

    public ly9(ny9 ny9Var) {
        this.a = ny9Var;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            nm.h3(new vm9(this, (byte) 14));
        }
    }
}
