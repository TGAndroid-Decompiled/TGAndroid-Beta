package defpackage;

import android.view.ViewGroup;
import java.util.WeakHashMap;
public final class rp implements Runnable {
    public final byte a;
    public final cq b;

    public rp(cq cqVar, byte b) {
        this.a = b;
        this.b = cqVar;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        cq cqVar = this.b;
        switch (b) {
            case 0:
                if ((cqVar.m0 & 1) != 0) {
                    cqVar.j(0);
                }
                if ((cqVar.m0 & 4096) != 0) {
                    cqVar.j(108);
                }
                cqVar.l0 = false;
                cqVar.m0 = 0;
                return;
            default:
                cqVar.I.showAtLocation(cqVar.H, 55, 0, 0);
                t3d t3dVar = cqVar.K;
                if (t3dVar != null) {
                    t3dVar.b();
                }
                if (cqVar.M && (viewGroup = cqVar.N) != null) {
                    WeakHashMap weakHashMap = c2d.a;
                    if (viewGroup.isLaidOut()) {
                        cqVar.H.setAlpha(0.0f);
                        t3d a = c2d.a(cqVar.H);
                        a.a(1.0f);
                        cqVar.K = a;
                        a.d(new sp(this, (byte) 0));
                        return;
                    }
                }
                cqVar.H.setAlpha(1.0f);
                cqVar.H.setVisibility(0);
                return;
        }
    }
}
