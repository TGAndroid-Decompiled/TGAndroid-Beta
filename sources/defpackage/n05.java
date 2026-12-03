package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class n05 implements qic {
    public final byte a;
    public final i15 b;

    public n05(i15 i15Var, byte b) {
        this.a = b;
        this.b = i15Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        i15 i15Var = this.b;
        switch (b) {
            case 0:
                i15Var.q2.setTitleMinSideInset(pl.M(6.0f) + ((Integer) obj).intValue());
                return;
            default:
                List list = (List) obj;
                if (i15Var.getContext() != null && !i15Var.I) {
                    ArrayList c = mo0.c(1, list);
                    i15Var.Q1 = c;
                    List d = mo0.d(c);
                    i15Var.Q1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        i15Var.W0();
                        lfc lfcVar = i15Var.P1;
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
