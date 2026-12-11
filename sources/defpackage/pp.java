package defpackage;

import android.view.ViewGroup;
import java.util.WeakHashMap;
public final class pp implements Runnable {
    public final byte a;
    public final aq b;

    public pp(aq aqVar, byte b) {
        this.a = b;
        this.b = aqVar;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        aq aqVar = this.b;
        switch (b) {
            case 0:
                if ((aqVar.j0 & 1) != 0) {
                    aqVar.j(0);
                }
                if ((aqVar.j0 & 4096) != 0) {
                    aqVar.j(108);
                }
                aqVar.i0 = false;
                aqVar.j0 = 0;
                return;
            default:
                aqVar.F.showAtLocation(aqVar.E, 55, 0, 0);
                grc grcVar = aqVar.H;
                if (grcVar != null) {
                    grcVar.b();
                }
                if (aqVar.J && (viewGroup = aqVar.K) != null) {
                    WeakHashMap weakHashMap = qpc.a;
                    if (viewGroup.isLaidOut()) {
                        aqVar.E.setAlpha(0.0f);
                        grc a = qpc.a(aqVar.E);
                        a.a(1.0f);
                        aqVar.H = a;
                        a.d(new qp(this, (byte) 0));
                        return;
                    }
                }
                aqVar.E.setAlpha(1.0f);
                aqVar.E.setVisibility(0);
                return;
        }
    }
}
