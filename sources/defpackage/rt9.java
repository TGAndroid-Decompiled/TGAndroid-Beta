package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class rt9 extends VoIPService.ProxyVideoSink {
    public final ut9 a;

    public rt9(ut9 ut9Var) {
        this.a = ut9Var;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            hl.d3(new j99(this, (byte) 19));
        }
    }
}
