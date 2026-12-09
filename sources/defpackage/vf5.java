package defpackage;

import java.util.ArrayList;
import org.webrtc.RendererCommon;
public final class vf5 implements RendererCommon.RendererEvents {
    public final yf5 a;

    public vf5(yf5 yf5Var) {
        this.a = yf5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        ArrayList arrayList = this.a.m0;
        for (int i = 0; i < arrayList.size(); i++) {
            bm.r((Runnable) arrayList.get(i));
            ((Runnable) arrayList.get(i)).run();
        }
        arrayList.clear();
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
