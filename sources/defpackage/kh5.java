package defpackage;

import org.webrtc.RendererCommon;
public final class kh5 implements RendererCommon.RendererEvents {
    public final lh5 a;

    public kh5(lh5 lh5Var) {
        this.a = lh5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        bm.f3(new wb5(this.a, (byte) 8));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new wb5(this.a, (byte) 8));
    }
}
