package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class n6a extends VoIPService.ProxyVideoSink {
    public final q6a a;

    public n6a(q6a q6aVar) {
        this.a = q6aVar;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            cm.f3(new w0a(this, (byte) 6));
        }
    }
}
