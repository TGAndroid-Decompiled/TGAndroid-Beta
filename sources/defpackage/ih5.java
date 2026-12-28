package defpackage;

import java.util.ArrayList;
import org.webrtc.RendererCommon;
public final class ih5 implements RendererCommon.RendererEvents {
    public final lh5 a;

    public ih5(lh5 lh5Var) {
        this.a = lh5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        ArrayList arrayList = this.a.p0;
        for (int i = 0; i < arrayList.size(); i++) {
            nm.r((Runnable) arrayList.get(i));
            ((Runnable) arrayList.get(i)).run();
        }
        arrayList.clear();
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
