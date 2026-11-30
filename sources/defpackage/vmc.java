package defpackage;

import org.webrtc.RendererCommon;
public final class vmc implements RendererCommon.RendererEvents {
    public final enc a;

    public vmc(enc encVar) {
        this.a = encVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        gl.d3(new l1c(this, (byte) 24));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
