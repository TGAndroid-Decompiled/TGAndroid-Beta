package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class tu9 extends VoIPService.ProxyVideoSink {
    public final wu9 a;

    public tu9(wu9 wu9Var) {
        this.a = wu9Var;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            gl.d3(new ba9(this, (byte) 21));
        }
    }
}
