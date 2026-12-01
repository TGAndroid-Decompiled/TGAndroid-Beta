package defpackage;

import org.webrtc.RendererCommon;
public final class npc implements RendererCommon.RendererEvents {
    public final vpc a;

    public npc(vpc vpcVar) {
        this.a = vpcVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        gl.d3(new lpc(this, (byte) 1));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        gl.d3(new oxa((byte) 12));
    }
}
