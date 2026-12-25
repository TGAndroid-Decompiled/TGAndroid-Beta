package defpackage;

import java.util.ArrayList;
import org.webrtc.RendererCommon;
public final class rm5 implements RendererCommon.RendererEvents {
    public final um5 a;

    public rm5(um5 um5Var) {
        this.a = um5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        ArrayList arrayList = this.a.p0;
        for (int i = 0; i < arrayList.size(); i++) {
            cn.r((Runnable) arrayList.get(i));
            ((Runnable) arrayList.get(i)).run();
        }
        arrayList.clear();
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
