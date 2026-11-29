package defpackage;

import org.webrtc.RendererCommon;
public final class uc5 implements RendererCommon.RendererEvents {
    public final vc5 a;

    public uc5(vc5 vc5Var) {
        this.a = vc5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        hm.c3(new na5(this.a, (byte) 6));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        hm.c3(new na5(this.a, (byte) 6));
    }
}
