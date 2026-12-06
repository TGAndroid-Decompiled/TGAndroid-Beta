package defpackage;

import org.webrtc.RendererCommon;
public final class dsc implements RendererCommon.RendererEvents {
    public final msc a;

    public dsc(msc mscVar) {
        this.a = mscVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        ul.e3(new unc(this, (byte) 4));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
