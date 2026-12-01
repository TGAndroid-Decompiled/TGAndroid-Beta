package defpackage;

import org.webrtc.RendererCommon;
public final class fpc implements RendererCommon.RendererEvents {
    public final ppc a;

    public fpc(ppc ppcVar) {
        this.a = ppcVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        gl.d3(new cxb(this, (byte) 29));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
