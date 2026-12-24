package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class u0a extends VoIPService.ProxyVideoSink {
    public final x0a a;

    public u0a(x0a x0aVar) {
        this.a = x0aVar;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            bm.g3(new gx9(this, (byte) 4));
        }
    }
}
