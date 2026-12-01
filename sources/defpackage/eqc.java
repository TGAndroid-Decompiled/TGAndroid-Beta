package defpackage;

import org.webrtc.RendererCommon;
public final class eqc implements RendererCommon.RendererEvents {
    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        gl.d3(new kxa((byte) 12));
    }

    @Override
    public final void onFirstFrameRendered() {
    }
}
