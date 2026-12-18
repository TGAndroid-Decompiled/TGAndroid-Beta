package defpackage;

import org.webrtc.RendererCommon;
public final class gm5 implements RendererCommon.RendererEvents {
    public final hm5 a;

    public gm5(hm5 hm5Var) {
        this.a = hm5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        cm.f3(new ff5(this.a, (byte) 9));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        cm.f3(new ff5(this.a, (byte) 9));
    }
}
