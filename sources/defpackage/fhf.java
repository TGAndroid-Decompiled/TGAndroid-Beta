package defpackage;

import org.webrtc.RendererCommon;
public final class fhf implements RendererCommon.RendererEvents {
    public final lhf a;

    public fhf(lhf lhfVar) {
        this.a = lhfVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        nm.h3(new ehf(this, (byte) 0));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        nm.h3(new u0b((byte) 12));
    }
}
