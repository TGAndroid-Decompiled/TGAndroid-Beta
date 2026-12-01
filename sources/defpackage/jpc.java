package defpackage;

import org.webrtc.RendererCommon;
public final class jpc implements RendererCommon.RendererEvents {
    public final spc a;

    public jpc(spc spcVar) {
        this.a = spcVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        gl.d3(new ixb(this, (byte) 29));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        gl.d3(new nxa((byte) 12));
    }
}
