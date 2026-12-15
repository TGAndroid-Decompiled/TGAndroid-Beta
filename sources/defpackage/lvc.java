package defpackage;

import org.webrtc.RendererCommon;
public final class lvc implements RendererCommon.RendererEvents {
    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new gxa((byte) 14));
    }

    @Override
    public final void onFirstFrameRendered() {
    }
}
