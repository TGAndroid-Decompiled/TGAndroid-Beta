package defpackage;

import org.webrtc.RendererCommon;
public final class puc implements RendererCommon.RendererEvents {
    public final yuc a;

    public puc(yuc yucVar) {
        this.a = yucVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        bm.f3(new toc(this, (byte) 11));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
