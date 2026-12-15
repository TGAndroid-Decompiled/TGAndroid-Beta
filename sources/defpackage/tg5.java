package defpackage;

import java.util.ArrayList;
import org.webrtc.RendererCommon;
public final class tg5 implements RendererCommon.RendererEvents {
    public final wg5 a;

    public tg5(wg5 wg5Var) {
        this.a = wg5Var;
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
