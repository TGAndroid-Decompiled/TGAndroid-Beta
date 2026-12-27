package defpackage;

import org.webrtc.RendererCommon;
public final class qqe implements RendererCommon.RendererEvents {
    public final yqe a;

    public qqe(yqe yqeVar) {
        this.a = yqeVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        an.h3(new g8e(this, (byte) 27));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        an.h3(new wbb((byte) 12));
    }
}
