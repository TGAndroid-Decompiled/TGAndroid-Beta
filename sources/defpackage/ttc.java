package defpackage;

import org.webrtc.RendererCommon;
public final class ttc implements RendererCommon.RendererEvents {
    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new mta((byte) 15));
    }

    @Override
    public final void onFirstFrameRendered() {
    }
}
