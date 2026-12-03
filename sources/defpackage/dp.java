package defpackage;

import android.view.ViewGroup;
import java.util.WeakHashMap;
public final class dp implements Runnable {
    public final byte a;
    public final op b;

    public dp(op opVar, byte b) {
        this.a = b;
        this.b = opVar;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        op opVar = this.b;
        switch (b) {
            case 0:
                if ((opVar.j0 & 1) != 0) {
                    opVar.j(0);
                }
                if ((opVar.j0 & 4096) != 0) {
                    opVar.j(108);
                }
                opVar.i0 = false;
                opVar.j0 = 0;
                return;
            default:
                opVar.F.showAtLocation(opVar.E, 55, 0, 0);
                bpc bpcVar = opVar.H;
                if (bpcVar != null) {
                    bpcVar.b();
                }
                if (opVar.J && (viewGroup = opVar.K) != null) {
                    WeakHashMap weakHashMap = knc.a;
                    if (viewGroup.isLaidOut()) {
                        opVar.E.setAlpha(0.0f);
                        bpc a = knc.a(opVar.E);
                        a.a(1.0f);
                        opVar.H = a;
                        a.d(new ep(this, (byte) 0));
                        return;
                    }
                }
                opVar.E.setAlpha(1.0f);
                opVar.E.setVisibility(0);
                return;
        }
    }
}
