package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class m05 implements qic {
    public final byte a;
    public final h15 b;

    public m05(h15 h15Var, byte b) {
        this.a = b;
        this.b = h15Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        h15 h15Var = this.b;
        switch (b) {
            case 0:
                h15Var.q2.setTitleMinSideInset(ol.M(6.0f) + ((Integer) obj).intValue());
                return;
            default:
                List list = (List) obj;
                if (h15Var.getContext() != null && !h15Var.I) {
                    ArrayList c = lo0.c(1, list);
                    h15Var.Q1 = c;
                    List d = lo0.d(c);
                    h15Var.Q1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        h15Var.W0();
                        lfc lfcVar = h15Var.P1;
                        if (lfcVar != null) {
                            lfcVar.O(true);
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
