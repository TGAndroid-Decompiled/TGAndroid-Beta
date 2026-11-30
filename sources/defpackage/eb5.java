package defpackage;

import java.util.ArrayList;
import org.webrtc.RendererCommon;
public final class eb5 implements RendererCommon.RendererEvents {
    public final hb5 a;

    public eb5(hb5 hb5Var) {
        this.a = hb5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        ArrayList arrayList = this.a.m0;
        for (int i = 0; i < arrayList.size(); i++) {
            gl.r((Runnable) arrayList.get(i));
            ((Runnable) arrayList.get(i)).run();
        }
        arrayList.clear();
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
