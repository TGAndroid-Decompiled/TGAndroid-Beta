package defpackage;

import org.webrtc.RendererCommon;
public final class nsc implements RendererCommon.RendererEvents {
    public final vsc a;

    public nsc(vsc vscVar) {
        this.a = vscVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        am.f3(new jnc(this, (byte) 9));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        am.f3(new fta((byte) 15));
    }
}
