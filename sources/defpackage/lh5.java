package defpackage;

import org.webrtc.RendererCommon;
public final class lh5 implements RendererCommon.RendererEvents {
    public final mh5 a;

    public lh5(mh5 mh5Var) {
        this.a = mh5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        bm.f3(new xb5(this.a, (byte) 8));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new xb5(this.a, (byte) 8));
    }
}
