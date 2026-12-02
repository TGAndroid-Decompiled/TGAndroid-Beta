package defpackage;

import org.webrtc.RendererCommon;
public final class hqc implements RendererCommon.RendererEvents {
    public final qqc a;

    public hqc(qqc qqcVar) {
        this.a = qqcVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        ol.d3(new dyb(this, (byte) 29));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        ol.d3(new hya((byte) 12));
    }
}
