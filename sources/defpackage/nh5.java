package defpackage;

import org.webrtc.RendererCommon;
public final class nh5 implements RendererCommon.RendererEvents {
    public final oh5 a;

    public nh5(oh5 oh5Var) {
        this.a = oh5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        bm.f3(new ra5(this.a, (byte) 9));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new ra5(this.a, (byte) 9));
    }
}
