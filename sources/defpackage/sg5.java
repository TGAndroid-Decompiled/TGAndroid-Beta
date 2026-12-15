package defpackage;

import java.util.ArrayList;
import org.webrtc.RendererCommon;
public final class sg5 implements RendererCommon.RendererEvents {
    public final vg5 a;

    public sg5(vg5 vg5Var) {
        this.a = vg5Var;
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
