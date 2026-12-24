package defpackage;

import org.webrtc.RendererCommon;
public final class nn5 implements RendererCommon.RendererEvents {
    public final on5 a;

    public nn5(on5 on5Var) {
        this.a = on5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        cn.g3(new rb5(this.a, (byte) 15));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        cn.g3(new rb5(this.a, (byte) 15));
    }
}
