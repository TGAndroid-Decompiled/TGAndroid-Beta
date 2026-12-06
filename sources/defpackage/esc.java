package defpackage;

import org.webrtc.RendererCommon;
public final class esc implements RendererCommon.RendererEvents {
    public final msc a;

    public esc(msc mscVar) {
        this.a = mscVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        ul.e3(new unc(this, (byte) 5));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        ul.e3(new eva((byte) 14));
    }
}
