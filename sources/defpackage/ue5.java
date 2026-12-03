package defpackage;

import org.webrtc.RendererCommon;
public final class ue5 implements RendererCommon.RendererEvents {
    public final ve5 a;

    public ue5(ve5 ve5Var) {
        this.a = ve5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        ol.d3(new qc5(this.a, (byte) 5));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        ol.d3(new qc5(this.a, (byte) 5));
    }
}
