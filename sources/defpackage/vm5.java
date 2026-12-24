package defpackage;

import java.util.ArrayList;
import org.webrtc.RendererCommon;
public final class vm5 implements RendererCommon.RendererEvents {
    public final ym5 a;

    public vm5(ym5 ym5Var) {
        this.a = ym5Var;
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
