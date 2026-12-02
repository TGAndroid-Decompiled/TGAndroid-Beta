package defpackage;

import java.util.ArrayList;
import org.webrtc.RendererCommon;
public final class ce5 implements RendererCommon.RendererEvents {
    public final fe5 a;

    public ce5(fe5 fe5Var) {
        this.a = fe5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        ArrayList arrayList = this.a.m0;
        for (int i = 0; i < arrayList.size(); i++) {
            ol.r((Runnable) arrayList.get(i));
            ((Runnable) arrayList.get(i)).run();
        }
        arrayList.clear();
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
