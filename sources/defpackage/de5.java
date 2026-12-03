package defpackage;

import java.util.ArrayList;
import org.webrtc.RendererCommon;
public final class de5 implements RendererCommon.RendererEvents {
    public final ge5 a;

    public de5(ge5 ge5Var) {
        this.a = ge5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        ArrayList arrayList = this.a.m0;
        for (int i = 0; i < arrayList.size(); i++) {
            pl.r((Runnable) arrayList.get(i));
            ((Runnable) arrayList.get(i)).run();
        }
        arrayList.clear();
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
