package defpackage;

import org.webrtc.RendererCommon;
public final class foc implements RendererCommon.RendererEvents {
    public final noc a;

    public foc(noc nocVar) {
        this.a = nocVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        hl.d3(new y1c(this, (byte) 27));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        hl.d3(new jwa((byte) 12));
    }
}
