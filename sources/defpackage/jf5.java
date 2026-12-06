package defpackage;

import org.webrtc.RendererCommon;
public final class jf5 implements RendererCommon.RendererEvents {
    public final kf5 a;

    public jf5(kf5 kf5Var) {
        this.a = kf5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        ul.e3(new dd5(this.a, (byte) 6));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        ul.e3(new dd5(this.a, (byte) 6));
    }
}
