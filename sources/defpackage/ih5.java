package defpackage;

import org.webrtc.RendererCommon;
public final class ih5 implements RendererCommon.RendererEvents {
    public final jh5 a;

    public ih5(jh5 jh5Var) {
        this.a = jh5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        bm.f3(new ub5(this.a, (byte) 8));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new ub5(this.a, (byte) 8));
    }
}
