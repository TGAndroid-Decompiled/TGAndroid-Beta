package defpackage;

import org.webrtc.RendererCommon;
public final class ouc implements RendererCommon.RendererEvents {
    public final wuc a;

    public ouc(wuc wucVar) {
        this.a = wucVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        bm.f3(new roc(this, (byte) 12));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new gxa((byte) 14));
    }
}
