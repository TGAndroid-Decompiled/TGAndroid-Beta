package defpackage;

import org.webrtc.RendererCommon;
public final class en5 implements RendererCommon.RendererEvents {
    public final fn5 a;

    public en5(fn5 fn5Var) {
        this.a = fn5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        an.h3(new lb5(this.a, (byte) 15));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        an.h3(new lb5(this.a, (byte) 15));
    }
}
