package defpackage;

import java.util.ArrayList;
import org.webrtc.RendererCommon;
public final class mm5 implements RendererCommon.RendererEvents {
    public final pm5 a;

    public mm5(pm5 pm5Var) {
        this.a = pm5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        ArrayList arrayList = this.a.p0;
        for (int i = 0; i < arrayList.size(); i++) {
            an.r((Runnable) arrayList.get(i));
            ((Runnable) arrayList.get(i)).run();
        }
        arrayList.clear();
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
