package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class u7a extends VoIPService.ProxyVideoSink {
    public final x7a a;

    public u7a(x7a x7aVar) {
        this.a = x7aVar;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            an.h3(new ay9(this, (byte) 11));
        }
    }
}
