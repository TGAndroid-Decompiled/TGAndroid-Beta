package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class b15 implements mkc {
    public final byte a;
    public final w15 b;

    public b15(w15 w15Var, byte b) {
        this.a = b;
        this.b = w15Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        w15 w15Var = this.b;
        switch (b) {
            case 0:
                w15Var.q2.setTitleMinSideInset(ul.M(6.0f) + ((Integer) obj).intValue());
                return;
            default:
                List list = (List) obj;
                if (w15Var.getContext() != null && !w15Var.I) {
                    ArrayList c = ro0.c(1, list);
                    w15Var.Q1 = c;
                    List d = ro0.d(c);
                    w15Var.Q1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        w15Var.W0();
                        hhc hhcVar = w15Var.P1;
                        if (hhcVar != null) {
                            hhcVar.O(true);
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
