package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ub4 implements Runnable {
    public final byte a;
    public final dc4 b;
    public final ec4 c;

    public ub4(dc4 dc4Var, ec4 ec4Var, byte b) {
        this.a = b;
        this.b = dc4Var;
        this.c = ec4Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                dc4 dc4Var = this.b;
                ec4 ec4Var = this.c;
                ArrayList arrayList = dc4Var.m;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    dc4Var.m = arrayList;
                }
                if (ec4Var != null && !arrayList.contains(ec4Var)) {
                    dc4Var.m.add(ec4Var);
                }
                if (!dc4Var.m.isEmpty()) {
                    Utilities.d.a(dc4Var.f1);
                }
                if (ec4Var != null && dc4Var.Y != 1 && dc4Var.Y != 0) {
                    ec4Var.a();
                    return;
                }
                return;
            default:
                dc4 dc4Var2 = this.b;
                ec4 ec4Var2 = this.c;
                if (dc4Var2.m != null) {
                    yc4.d("FileLoadOperation " + dc4Var2.r + " removing stream listener " + ec4Var2);
                    dc4Var2.m.remove(ec4Var2);
                    return;
                }
                return;
        }
    }
}
