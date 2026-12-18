package defpackage;

import org.webrtc.RendererCommon;
public final class a5d implements RendererCommon.RendererEvents {
    public final i5d a;

    public a5d(i5d i5dVar) {
        this.a = i5dVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        cm.f3(new noc(this, (byte) 24));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        cm.f3(new f5b((byte) 14));
    }
}
