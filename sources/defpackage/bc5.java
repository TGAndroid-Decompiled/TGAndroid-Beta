package defpackage;

import java.util.ArrayList;
import org.webrtc.RendererCommon;
public final class bc5 implements RendererCommon.RendererEvents {
    public final ec5 a;

    public bc5(ec5 ec5Var) {
        this.a = ec5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        ArrayList arrayList = this.a.m0;
        for (int i = 0; i < arrayList.size(); i++) {
            hm.r((Runnable) arrayList.get(i));
            ((Runnable) arrayList.get(i)).run();
        }
        arrayList.clear();
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
