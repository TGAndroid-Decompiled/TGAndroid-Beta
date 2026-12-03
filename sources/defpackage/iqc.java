package defpackage;

import org.webrtc.RendererCommon;
public final class iqc implements RendererCommon.RendererEvents {
    public final qqc a;

    public iqc(qqc qqcVar) {
        this.a = qqcVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        pl.e3(new hqc(this, (byte) 0));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        pl.e3(new hya((byte) 12));
    }
}
