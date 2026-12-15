package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ve4 implements Runnable {
    public final byte a;
    public final ef4 b;
    public final ff4 c;

    public ve4(ef4 ef4Var, ff4 ff4Var, byte b) {
        this.a = b;
        this.b = ef4Var;
        this.c = ff4Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ef4 ef4Var = this.b;
                ff4 ff4Var = this.c;
                ArrayList arrayList = ef4Var.m;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    ef4Var.m = arrayList;
                }
                if (ff4Var != null && !arrayList.contains(ff4Var)) {
                    ef4Var.m.add(ff4Var);
                }
                if (!ef4Var.m.isEmpty()) {
                    Utilities.d.a(ef4Var.f1);
                }
                if (ff4Var != null && ef4Var.Y != 1 && ef4Var.Y != 0) {
                    ff4Var.a();
                    return;
                }
                return;
            default:
                ef4 ef4Var2 = this.b;
                ff4 ff4Var2 = this.c;
                if (ef4Var2.m != null) {
                    zf4.d("FileLoadOperation " + ef4Var2.r + " removing stream listener " + ff4Var2);
                    ef4Var2.m.remove(ff4Var2);
                    return;
                }
                return;
        }
    }
}
