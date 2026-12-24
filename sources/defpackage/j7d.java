package defpackage;

import org.webrtc.RendererCommon;
public final class j7d implements RendererCommon.RendererEvents {
    public final r7d a;

    public j7d(r7d r7dVar) {
        this.a = r7dVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        cn.g3(new bpc(this, (byte) 26));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        cn.g3(new ccb((byte) 13));
    }
}
