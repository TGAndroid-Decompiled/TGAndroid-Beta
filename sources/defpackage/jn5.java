package defpackage;

import org.webrtc.RendererCommon;
public final class jn5 implements RendererCommon.RendererEvents {
    public final kn5 a;

    public jn5(kn5 kn5Var) {
        this.a = kn5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        cn.g3(new w85(this.a, (byte) 17));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        cn.g3(new w85(this.a, (byte) 17));
    }
}
