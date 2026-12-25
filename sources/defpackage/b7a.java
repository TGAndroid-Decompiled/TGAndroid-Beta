package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class b7a extends VoIPService.ProxyVideoSink {
    public final e7a a;

    public b7a(e7a e7aVar) {
        this.a = e7aVar;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            cn.g3(new ov9(this, (byte) 13));
        }
    }
}
