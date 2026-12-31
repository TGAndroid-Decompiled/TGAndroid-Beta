package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class gu9 extends VoIPService.ProxyVideoSink {
    public final iu9 a;

    public gu9(iu9 iu9Var) {
        this.a = iu9Var;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            pm.h3(new jj9(this, (byte) 13));
        }
    }
}
