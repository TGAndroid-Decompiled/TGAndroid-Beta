package defpackage;

import org.webrtc.RendererCommon;
public final class hqc implements RendererCommon.RendererEvents {
    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        gl.d3(new nxa((byte) 12));
    }

    @Override
    public final void onFirstFrameRendered() {
    }
}
