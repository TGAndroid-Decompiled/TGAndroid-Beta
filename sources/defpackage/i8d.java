package defpackage;

import org.webrtc.RendererCommon;
public final class i8d implements RendererCommon.RendererEvents {
    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        cn.g3(new ccb((byte) 13));
    }

    @Override
    public final void onFirstFrameRendered() {
    }
}
