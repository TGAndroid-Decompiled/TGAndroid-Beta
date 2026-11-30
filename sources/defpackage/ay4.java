package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class ay4 implements gfc {
    public final byte a;
    public final vy4 b;

    public ay4(vy4 vy4Var, byte b) {
        this.a = b;
        this.b = vy4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        vy4 vy4Var = this.b;
        switch (b) {
            case 0:
                vy4Var.u2.setTitleMinSideInset(gl.M(6.0f) + ((Integer) obj).intValue());
                return;
            default:
                List list = (List) obj;
                if (vy4Var.getContext() != null && !vy4Var.J) {
                    ArrayList c = on0.c(1, list);
                    vy4Var.U1 = c;
                    List d = on0.d(c);
                    vy4Var.U1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        vy4Var.c1();
                        ccc cccVar = vy4Var.T1;
                        if (cccVar != null) {
                            cccVar.O(true);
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
