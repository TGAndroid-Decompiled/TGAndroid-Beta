package defpackage;

import java.util.ArrayList;
import org.webrtc.RendererCommon;
public final class qg5 implements RendererCommon.RendererEvents {
    public final tg5 a;

    public qg5(tg5 tg5Var) {
        this.a = tg5Var;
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
