package defpackage;

import org.webrtc.RendererCommon;
public final class frc implements RendererCommon.RendererEvents {
    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        pl.e3(new hya((byte) 12));
    }

    @Override
    public final void onFirstFrameRendered() {
    }
}
