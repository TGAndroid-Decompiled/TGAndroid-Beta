package defpackage;

import org.webrtc.RendererCommon;
public final class i7d implements RendererCommon.RendererEvents {
    public final r7d a;

    public i7d(r7d r7dVar) {
        this.a = r7dVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        cn.g3(new bpc(this, (byte) 25));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
