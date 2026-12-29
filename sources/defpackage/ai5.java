package defpackage;

import org.webrtc.RendererCommon;
public final class ai5 implements RendererCommon.RendererEvents {
    public final bi5 a;

    public ai5(bi5 bi5Var) {
        this.a = bi5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        nm.h3(new s45(this.a, (byte) 17));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        nm.h3(new s45(this.a, (byte) 17));
    }
}
