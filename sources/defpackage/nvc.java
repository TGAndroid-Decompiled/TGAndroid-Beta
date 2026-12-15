package defpackage;

import org.webrtc.RendererCommon;
public final class nvc implements RendererCommon.RendererEvents {
    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new hxa((byte) 14));
    }

    @Override
    public final void onFirstFrameRendered() {
    }
}
