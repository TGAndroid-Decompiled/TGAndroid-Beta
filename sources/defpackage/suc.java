package defpackage;

import org.webrtc.RendererCommon;
public final class suc implements RendererCommon.RendererEvents {
    public final avc a;

    public suc(avc avcVar) {
        this.a = avcVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        bm.f3(new tlc(this, (byte) 13));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new jxa((byte) 14));
    }
}
