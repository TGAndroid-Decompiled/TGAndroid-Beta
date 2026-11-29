package defpackage;

import org.webrtc.RendererCommon;
public final class hnc implements RendererCommon.RendererEvents {
    public final pnc a;

    public hnc(pnc pncVar) {
        this.a = pncVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        hm.c3(new l0c(this, (byte) 27));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        hm.c3(new jva((byte) 11));
    }
}
