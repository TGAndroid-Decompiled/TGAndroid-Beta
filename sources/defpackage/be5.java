package defpackage;

import org.webrtc.RendererCommon;
public final class be5 implements RendererCommon.RendererEvents {
    public final ce5 a;

    public be5(ce5 ce5Var) {
        this.a = ce5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        gl.d3(new kc5(this.a, (byte) 4));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        gl.d3(new kc5(this.a, (byte) 4));
    }
}
