package defpackage;

import android.view.ViewGroup;
import java.util.WeakHashMap;
public final class eq implements Runnable {
    public final byte a;
    public final pq b;

    public eq(pq pqVar, byte b) {
        this.a = b;
        this.b = pqVar;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        pq pqVar = this.b;
        switch (b) {
            case 0:
                if ((pqVar.m0 & 1) != 0) {
                    pqVar.k(0);
                }
                if ((pqVar.m0 & 4096) != 0) {
                    pqVar.k(108);
                }
                pqVar.l0 = false;
                pqVar.m0 = 0;
                return;
            default:
                pqVar.I.showAtLocation(pqVar.H, 55, 0, 0);
                yrf yrfVar = pqVar.K;
                if (yrfVar != null) {
                    yrfVar.b();
                }
                if (pqVar.M && (viewGroup = pqVar.N) != null) {
                    WeakHashMap weakHashMap = fqf.a;
                    if (viewGroup.isLaidOut()) {
                        pqVar.H.setAlpha(0.0f);
                        yrf a = fqf.a(pqVar.H);
                        a.a(1.0f);
                        pqVar.K = a;
                        a.d(new fq(this, (byte) 0));
                        return;
                    }
                }
                pqVar.H.setAlpha(1.0f);
                pqVar.H.setVisibility(0);
                return;
        }
    }
}
