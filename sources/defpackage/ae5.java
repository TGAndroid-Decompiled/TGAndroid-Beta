package defpackage;

import org.webrtc.RendererCommon;
public final class ae5 implements RendererCommon.RendererEvents {
    public final be5 a;

    public ae5(be5 be5Var) {
        this.a = be5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        gl.d3(new tb5(this.a, (byte) 6));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        gl.d3(new tb5(this.a, (byte) 6));
    }
}
