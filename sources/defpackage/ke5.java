package defpackage;

import java.util.ArrayList;
import org.webrtc.RendererCommon;
public final class ke5 implements RendererCommon.RendererEvents {
    public final ne5 a;

    public ke5(ne5 ne5Var) {
        this.a = ne5Var;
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
