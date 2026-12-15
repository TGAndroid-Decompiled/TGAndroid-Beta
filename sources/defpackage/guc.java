package defpackage;

import org.webrtc.RendererCommon;
public final class guc implements RendererCommon.RendererEvents {
    public final ouc a;

    public guc(ouc oucVar) {
        this.a = oucVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        bm.f3(new koc(this, (byte) 12));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new dxa((byte) 14));
    }
}
