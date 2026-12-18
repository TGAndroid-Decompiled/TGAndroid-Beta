package defpackage;

import java.util.ArrayList;
import org.webrtc.RendererCommon;
public final class ol5 implements RendererCommon.RendererEvents {
    public final rl5 a;

    public ol5(rl5 rl5Var) {
        this.a = rl5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        ArrayList arrayList = this.a.p0;
        for (int i = 0; i < arrayList.size(); i++) {
            cm.r((Runnable) arrayList.get(i));
            ((Runnable) arrayList.get(i)).run();
        }
        arrayList.clear();
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
