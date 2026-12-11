package defpackage;

import org.webrtc.RendererCommon;
public final class ktc implements RendererCommon.RendererEvents {
    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        am.f3(new fta((byte) 15));
    }

    @Override
    public final void onFirstFrameRendered() {
    }
}
