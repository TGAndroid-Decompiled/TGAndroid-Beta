package defpackage;

import org.webrtc.RendererCommon;
public final class vrc implements RendererCommon.RendererEvents {
    public final esc a;

    public vrc(esc escVar) {
        this.a = escVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        pl.e3(new nnc(this, (byte) 4));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
