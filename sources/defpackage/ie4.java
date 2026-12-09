package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ie4 implements Runnable {
    public final byte a;
    public final re4 b;
    public final se4 c;

    public ie4(re4 re4Var, se4 se4Var, byte b) {
        this.a = b;
        this.b = re4Var;
        this.c = se4Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                re4 re4Var = this.b;
                se4 se4Var = this.c;
                ArrayList arrayList = re4Var.m;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    re4Var.m = arrayList;
                }
                if (se4Var != null && !arrayList.contains(se4Var)) {
                    re4Var.m.add(se4Var);
                }
                if (!re4Var.m.isEmpty()) {
                    Utilities.d.a(re4Var.f1);
                }
                if (se4Var != null && re4Var.Y != 1 && re4Var.Y != 0) {
                    se4Var.a();
                    return;
                }
                return;
            default:
                re4 re4Var2 = this.b;
                se4 se4Var2 = this.c;
                if (re4Var2.m != null) {
                    mf4.d("FileLoadOperation " + re4Var2.r + " removing stream listener " + se4Var2);
                    re4Var2.m.remove(se4Var2);
                    return;
                }
                return;
        }
    }
}
