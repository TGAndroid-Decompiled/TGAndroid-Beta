package defpackage;

import android.view.ViewGroup;
import java.util.WeakHashMap;
public final class ip implements Runnable {
    public final byte a;
    public final tp b;

    public ip(tp tpVar, byte b) {
        this.a = b;
        this.b = tpVar;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        tp tpVar = this.b;
        switch (b) {
            case 0:
                if ((tpVar.j0 & 1) != 0) {
                    tpVar.j(0);
                }
                if ((tpVar.j0 & 4096) != 0) {
                    tpVar.j(108);
                }
                tpVar.i0 = false;
                tpVar.j0 = 0;
                return;
            default:
                tpVar.F.showAtLocation(tpVar.E, 55, 0, 0);
                xqc xqcVar = tpVar.H;
                if (xqcVar != null) {
                    xqcVar.b();
                }
                if (tpVar.J && (viewGroup = tpVar.K) != null) {
                    WeakHashMap weakHashMap = gpc.a;
                    if (viewGroup.isLaidOut()) {
                        tpVar.E.setAlpha(0.0f);
                        xqc a = gpc.a(tpVar.E);
                        a.a(1.0f);
                        tpVar.H = a;
                        a.d(new jp(this, (byte) 0));
                        return;
                    }
                }
                tpVar.E.setAlpha(1.0f);
                tpVar.E.setVisibility(0);
                return;
        }
    }
}
