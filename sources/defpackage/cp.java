package defpackage;

import android.view.ViewGroup;
import java.util.WeakHashMap;
public final class cp implements Runnable {
    public final byte a;
    public final np b;

    public cp(np npVar, byte b) {
        this.a = b;
        this.b = npVar;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        np npVar = this.b;
        switch (b) {
            case 0:
                if ((npVar.j0 & 1) != 0) {
                    npVar.j(0);
                }
                if ((npVar.j0 & 4096) != 0) {
                    npVar.j(108);
                }
                npVar.i0 = false;
                npVar.j0 = 0;
                return;
            default:
                npVar.F.showAtLocation(npVar.E, 55, 0, 0);
                apc apcVar = npVar.H;
                if (apcVar != null) {
                    apcVar.b();
                }
                if (npVar.J && (viewGroup = npVar.K) != null) {
                    WeakHashMap weakHashMap = jnc.a;
                    if (viewGroup.isLaidOut()) {
                        npVar.E.setAlpha(0.0f);
                        apc a = jnc.a(npVar.E);
                        a.a(1.0f);
                        npVar.H = a;
                        a.d(new dp(this, (byte) 0));
                        return;
                    }
                }
                npVar.E.setAlpha(1.0f);
                npVar.E.setVisibility(0);
                return;
        }
    }
}
