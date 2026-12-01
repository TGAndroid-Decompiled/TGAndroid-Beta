package defpackage;

import org.webrtc.RendererCommon;
public final class ipc implements RendererCommon.RendererEvents {
    public final spc a;

    public ipc(spc spcVar) {
        this.a = spcVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        gl.d3(new ixb(this, (byte) 28));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
