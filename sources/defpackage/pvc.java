package defpackage;

import org.webrtc.RendererCommon;
public final class pvc implements RendererCommon.RendererEvents {
    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new jxa((byte) 14));
    }

    @Override
    public final void onFirstFrameRendered() {
    }
}
