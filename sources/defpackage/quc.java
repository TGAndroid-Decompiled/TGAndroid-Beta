package defpackage;

import org.webrtc.RendererCommon;
public final class quc implements RendererCommon.RendererEvents {
    public final yuc a;

    public quc(yuc yucVar) {
        this.a = yucVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        bm.f3(new toc(this, (byte) 12));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new hxa((byte) 14));
    }
}
