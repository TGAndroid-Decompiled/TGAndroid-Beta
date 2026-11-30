package defpackage;

import org.webrtc.RendererCommon;
public final class cd5 implements RendererCommon.RendererEvents {
    public final dd5 a;

    public cd5(dd5 dd5Var) {
        this.a = dd5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        hl.d3(new ub5(this.a, (byte) 3));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        hl.d3(new ub5(this.a, (byte) 3));
    }
}
