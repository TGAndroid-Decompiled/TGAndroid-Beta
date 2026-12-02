package defpackage;

import org.webrtc.RendererCommon;
public final class ve5 implements RendererCommon.RendererEvents {
    public final we5 a;

    public ve5(we5 we5Var) {
        this.a = we5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        ol.d3(new rc5(this.a, (byte) 5));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        ol.d3(new rc5(this.a, (byte) 5));
    }
}
