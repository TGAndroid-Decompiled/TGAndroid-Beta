package defpackage;

import org.webrtc.RendererCommon;
public final class fuc implements RendererCommon.RendererEvents {
    public final ouc a;

    public fuc(ouc oucVar) {
        this.a = oucVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        bm.f3(new koc(this, (byte) 11));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
