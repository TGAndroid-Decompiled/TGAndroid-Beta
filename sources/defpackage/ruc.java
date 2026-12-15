package defpackage;

import org.webrtc.RendererCommon;
public final class ruc implements RendererCommon.RendererEvents {
    public final avc a;

    public ruc(avc avcVar) {
        this.a = avcVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        bm.f3(new tlc(this, (byte) 12));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
