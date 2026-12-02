package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class kv9 extends VoIPService.ProxyVideoSink {
    public final nv9 a;

    public kv9(nv9 nv9Var) {
        this.a = nv9Var;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            ol.d3(new ua9(this, (byte) 22));
        }
    }
}
