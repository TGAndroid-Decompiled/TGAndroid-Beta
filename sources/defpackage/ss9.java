package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class ss9 extends VoIPService.ProxyVideoSink {
    public final vs9 a;

    public ss9(vs9 vs9Var) {
        this.a = vs9Var;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            hm.c3(new j89(this, (byte) 20));
        }
    }
}
