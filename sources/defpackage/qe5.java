package defpackage;

import java.util.ArrayList;
import org.webrtc.RendererCommon;
public final class qe5 implements RendererCommon.RendererEvents {
    public final te5 a;

    public qe5(te5 te5Var) {
        this.a = te5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        ArrayList arrayList = this.a.m0;
        for (int i = 0; i < arrayList.size(); i++) {
            ul.r((Runnable) arrayList.get(i));
            ((Runnable) arrayList.get(i)).run();
        }
        arrayList.clear();
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
