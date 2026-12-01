package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class sz4 implements shc {
    public final byte a;
    public final n05 b;

    public sz4(n05 n05Var, byte b) {
        this.a = b;
        this.b = n05Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        n05 n05Var = this.b;
        switch (b) {
            case 0:
                n05Var.q2.setTitleMinSideInset(gl.M(6.0f) + ((Integer) obj).intValue());
                return;
            default:
                List list = (List) obj;
                if (n05Var.getContext() != null && !n05Var.I) {
                    ArrayList c = zn0.c(1, list);
                    n05Var.Q1 = c;
                    List d = zn0.d(c);
                    n05Var.Q1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        n05Var.W0();
                        oec oecVar = n05Var.P1;
                        if (oecVar != null) {
                            oecVar.O(true);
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
