package defpackage;

import java.util.ArrayList;
import org.webrtc.RendererCommon;
public final class jc5 implements RendererCommon.RendererEvents {
    public final mc5 a;

    public jc5(mc5 mc5Var) {
        this.a = mc5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        ArrayList arrayList = this.a.m0;
        for (int i = 0; i < arrayList.size(); i++) {
            hl.r((Runnable) arrayList.get(i));
            ((Runnable) arrayList.get(i)).run();
        }
        arrayList.clear();
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
