package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class jv9 extends VoIPService.ProxyVideoSink {
    public final mv9 a;

    public jv9(mv9 mv9Var) {
        this.a = mv9Var;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            ol.d3(new ta9(this, (byte) 22));
        }
    }
}
