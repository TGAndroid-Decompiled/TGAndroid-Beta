package defpackage;

import java.util.ArrayList;
import org.webrtc.RendererCommon;
public final class vg5 implements RendererCommon.RendererEvents {
    public final yg5 a;

    public vg5(yg5 yg5Var) {
        this.a = yg5Var;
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
