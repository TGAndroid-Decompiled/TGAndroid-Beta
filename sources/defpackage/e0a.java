package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class e0a extends VoIPService.ProxyVideoSink {
    public final g0a a;

    public e0a(g0a g0aVar) {
        this.a = g0aVar;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            nm.h3(new um9(this, (byte) 16));
        }
    }
}
