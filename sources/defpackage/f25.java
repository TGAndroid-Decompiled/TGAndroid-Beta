package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class f25 implements glc {
    public final byte a;
    public final a35 b;

    public f25(a35 a35Var, byte b) {
        this.a = b;
        this.b = a35Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        a35 a35Var = this.b;
        switch (b) {
            case 0:
                a35Var.q2.setTitleMinSideInset(bm.M(6.0f) + ((Integer) obj).intValue());
                return;
            default:
                List list = (List) obj;
                if (a35Var.getContext() != null && !a35Var.I) {
                    ArrayList c = wo0.c(1, list);
                    a35Var.Q1 = c;
                    List d = wo0.d(c);
                    a35Var.Q1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        a35Var.W0();
                        bic bicVar = a35Var.P1;
                        if (bicVar != null) {
                            bicVar.O(true);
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
