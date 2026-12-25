package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class nj4 implements Runnable {
    public final byte a;
    public final wj4 b;
    public final xj4 c;

    public nj4(wj4 wj4Var, xj4 xj4Var, byte b) {
        this.a = b;
        this.b = wj4Var;
        this.c = xj4Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                wj4 wj4Var = this.b;
                xj4 xj4Var = this.c;
                ArrayList arrayList = wj4Var.n;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    wj4Var.n = arrayList;
                }
                if (xj4Var != null && !arrayList.contains(xj4Var)) {
                    wj4Var.n.add(xj4Var);
                }
                if (!wj4Var.n.isEmpty()) {
                    Utilities.d.a(wj4Var.g1);
                }
                if (xj4Var != null && wj4Var.Z != 1 && wj4Var.Z != 0) {
                    xj4Var.a();
                    return;
                }
                return;
            default:
                wj4 wj4Var2 = this.b;
                xj4 xj4Var2 = this.c;
                if (wj4Var2.n != null) {
                    rk4.d("FileLoadOperation " + wj4Var2.s + " removing stream listener " + xj4Var2);
                    wj4Var2.n.remove(xj4Var2);
                    return;
                }
                return;
        }
    }
}
