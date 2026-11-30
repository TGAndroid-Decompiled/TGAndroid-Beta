package defpackage;

import org.webrtc.RendererCommon;
public final class unc implements RendererCommon.RendererEvents {
    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        gl.d3(new bva((byte) 11));
    }

    @Override
    public final void onFirstFrameRendered() {
    }
}
