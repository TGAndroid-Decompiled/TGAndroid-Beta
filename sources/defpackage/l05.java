package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class l05 implements pic {
    public final byte a;
    public final g15 b;

    public l05(g15 g15Var, byte b) {
        this.a = b;
        this.b = g15Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        g15 g15Var = this.b;
        switch (b) {
            case 0:
                g15Var.q2.setTitleMinSideInset(ol.M(6.0f) + ((Integer) obj).intValue());
                return;
            default:
                List list = (List) obj;
                if (g15Var.getContext() != null && !g15Var.I) {
                    ArrayList c = lo0.c(1, list);
                    g15Var.Q1 = c;
                    List d = lo0.d(c);
                    g15Var.Q1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        g15Var.W0();
                        kfc kfcVar = g15Var.P1;
                        if (kfcVar != null) {
                            kfcVar.O(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
