package defpackage;

import java.util.ArrayList;
import org.webrtc.RendererCommon;
public final class be5 implements RendererCommon.RendererEvents {
    public final ee5 a;

    public be5(ee5 ee5Var) {
        this.a = ee5Var;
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
