package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class rz4 implements phc {
    public final byte a;
    public final m05 b;

    public rz4(m05 m05Var, byte b) {
        this.a = b;
        this.b = m05Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        m05 m05Var = this.b;
        switch (b) {
            case 0:
                m05Var.q2.setTitleMinSideInset(gl.M(6.0f) + ((Integer) obj).intValue());
                return;
            default:
                List list = (List) obj;
                if (m05Var.getContext() != null && !m05Var.I) {
                    ArrayList c = zn0.c(1, list);
                    m05Var.Q1 = c;
                    List d = zn0.d(c);
                    m05Var.Q1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        m05Var.W0();
                        lec lecVar = m05Var.P1;
                        if (lecVar != null) {
                            lecVar.O(true);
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
