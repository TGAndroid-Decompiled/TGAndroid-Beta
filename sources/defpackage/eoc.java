package defpackage;

import org.webrtc.RendererCommon;
public final class eoc implements RendererCommon.RendererEvents {
    public final noc a;

    public eoc(noc nocVar) {
        this.a = nocVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        hl.d3(new y1c(this, (byte) 26));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
