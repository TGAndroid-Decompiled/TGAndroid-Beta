package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class b8a extends VoIPService.ProxyVideoSink {
    public final e8a a;

    public b8a(e8a e8aVar) {
        this.a = e8aVar;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            cn.g3(new hy9(this, (byte) 11));
        }
    }
}
