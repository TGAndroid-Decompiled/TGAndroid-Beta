package defpackage;

import org.webrtc.RendererCommon;
public final class ng5 implements RendererCommon.RendererEvents {
    public final og5 a;

    public ng5(og5 og5Var) {
        this.a = og5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        bm.f3(new k75(this.a, (byte) 10));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new k75(this.a, (byte) 10));
    }
}
