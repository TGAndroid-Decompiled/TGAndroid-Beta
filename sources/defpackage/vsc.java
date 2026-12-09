package defpackage;

import org.webrtc.RendererCommon;
public final class vsc implements RendererCommon.RendererEvents {
    public final etc a;

    public vsc(etc etcVar) {
        this.a = etcVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        bm.f3(new inc(this, (byte) 10));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
