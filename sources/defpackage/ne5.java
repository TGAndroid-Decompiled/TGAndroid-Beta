package defpackage;

import java.util.ArrayList;
import org.webrtc.RendererCommon;
public final class ne5 implements RendererCommon.RendererEvents {
    public final qe5 a;

    public ne5(qe5 qe5Var) {
        this.a = qe5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        ArrayList arrayList = this.a.p0;
        for (int i = 0; i < arrayList.size(); i++) {
            pm.r((Runnable) arrayList.get(i));
            ((Runnable) arrayList.get(i)).run();
        }
        arrayList.clear();
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
