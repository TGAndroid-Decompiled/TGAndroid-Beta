package defpackage;

import org.webrtc.RendererCommon;
public final class df5 implements RendererCommon.RendererEvents {
    public final ef5 a;

    public df5(ef5 ef5Var) {
        this.a = ef5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        pm.h3(new u65(this.a, (byte) 14));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        pm.h3(new u65(this.a, (byte) 14));
    }
}
