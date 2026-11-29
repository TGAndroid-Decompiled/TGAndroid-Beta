package defpackage;

import org.webrtc.RendererCommon;
public final class gnc implements RendererCommon.RendererEvents {
    public final pnc a;

    public gnc(pnc pncVar) {
        this.a = pncVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        hm.c3(new l0c(this, (byte) 26));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
