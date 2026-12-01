package defpackage;

import org.webrtc.RendererCommon;
public final class mpc implements RendererCommon.RendererEvents {
    public final vpc a;

    public mpc(vpc vpcVar) {
        this.a = vpcVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        gl.d3(new lpc(this, (byte) 0));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
