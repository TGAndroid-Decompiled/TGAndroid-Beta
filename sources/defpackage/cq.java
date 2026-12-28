package defpackage;

import android.view.ViewGroup;
import java.util.WeakHashMap;
public final class cq implements Runnable {
    public final byte a;
    public final nq b;

    public cq(nq nqVar, byte b) {
        this.a = b;
        this.b = nqVar;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        nq nqVar = this.b;
        switch (b) {
            case 0:
                if ((nqVar.m0 & 1) != 0) {
                    nqVar.k(0);
                }
                if ((nqVar.m0 & 4096) != 0) {
                    nqVar.k(108);
                }
                nqVar.l0 = false;
                nqVar.m0 = 0;
                return;
            default:
                nqVar.I.showAtLocation(nqVar.H, 55, 0, 0);
                xff xffVar = nqVar.K;
                if (xffVar != null) {
                    xffVar.b();
                }
                if (nqVar.M && (viewGroup = nqVar.N) != null) {
                    WeakHashMap weakHashMap = fef.a;
                    if (viewGroup.isLaidOut()) {
                        nqVar.H.setAlpha(0.0f);
                        xff a = fef.a(nqVar.H);
                        a.a(1.0f);
                        nqVar.K = a;
                        a.d(new dq(this, (byte) 0));
                        return;
                    }
                }
                nqVar.H.setAlpha(1.0f);
                nqVar.H.setVisibility(0);
                return;
        }
    }
}
