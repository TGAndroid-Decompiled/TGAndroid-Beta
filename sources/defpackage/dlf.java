package defpackage;

import org.webrtc.RendererCommon;
public final class dlf implements RendererCommon.RendererEvents {
    public final jlf a;

    public dlf(jlf jlfVar) {
        this.a = jlfVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        nm.h3(new zff(this, (byte) 8));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        nm.h3(new uua((byte) 16));
    }
}
