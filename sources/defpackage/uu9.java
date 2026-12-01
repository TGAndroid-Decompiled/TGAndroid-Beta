package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class uu9 extends VoIPService.ProxyVideoSink {
    public final xu9 a;

    public uu9(xu9 xu9Var) {
        this.a = xu9Var;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            gl.d3(new v89(this, (byte) 23));
        }
    }
}
