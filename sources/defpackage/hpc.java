package defpackage;

import org.webrtc.RendererCommon;
public final class hpc implements RendererCommon.RendererEvents {
    public final ppc a;

    public hpc(ppc ppcVar) {
        this.a = ppcVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        gl.d3(new gpc(this, (byte) 0));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        gl.d3(new kxa((byte) 12));
    }
}
