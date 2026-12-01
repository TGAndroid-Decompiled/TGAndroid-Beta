package defpackage;

import java.util.ArrayList;
import org.webrtc.RendererCommon;
public final class hd5 implements RendererCommon.RendererEvents {
    public final kd5 a;

    public hd5(kd5 kd5Var) {
        this.a = kd5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        ArrayList arrayList = this.a.m0;
        for (int i = 0; i < arrayList.size(); i++) {
            gl.r((Runnable) arrayList.get(i));
            ((Runnable) arrayList.get(i)).run();
        }
        arrayList.clear();
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
