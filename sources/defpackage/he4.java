package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class he4 implements Runnable {
    public final byte a;
    public final qe4 b;
    public final re4 c;

    public he4(qe4 qe4Var, re4 re4Var, byte b) {
        this.a = b;
        this.b = qe4Var;
        this.c = re4Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                qe4 qe4Var = this.b;
                re4 re4Var = this.c;
                ArrayList arrayList = qe4Var.m;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    qe4Var.m = arrayList;
                }
                if (re4Var != null && !arrayList.contains(re4Var)) {
                    qe4Var.m.add(re4Var);
                }
                if (!qe4Var.m.isEmpty()) {
                    Utilities.d.a(qe4Var.f1);
                }
                if (re4Var != null && qe4Var.Y != 1 && qe4Var.Y != 0) {
                    re4Var.a();
                    return;
                }
                return;
            default:
                qe4 qe4Var2 = this.b;
                re4 re4Var2 = this.c;
                if (qe4Var2.m != null) {
                    lf4.d("FileLoadOperation " + qe4Var2.r + " removing stream listener " + re4Var2);
                    qe4Var2.m.remove(re4Var2);
                    return;
                }
                return;
        }
    }
}
