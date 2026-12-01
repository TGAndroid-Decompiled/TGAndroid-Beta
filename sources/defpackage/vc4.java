package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class vc4 implements Runnable {
    public final byte a;
    public final ed4 b;
    public final fd4 c;

    public vc4(ed4 ed4Var, fd4 fd4Var, byte b) {
        this.a = b;
        this.b = ed4Var;
        this.c = fd4Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ed4 ed4Var = this.b;
                fd4 fd4Var = this.c;
                ArrayList arrayList = ed4Var.m;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    ed4Var.m = arrayList;
                }
                if (fd4Var != null && !arrayList.contains(fd4Var)) {
                    ed4Var.m.add(fd4Var);
                }
                if (!ed4Var.m.isEmpty()) {
                    Utilities.d.a(ed4Var.f1);
                }
                if (fd4Var != null && ed4Var.Y != 1 && ed4Var.Y != 0) {
                    fd4Var.a();
                    return;
                }
                return;
            default:
                ed4 ed4Var2 = this.b;
                fd4 fd4Var2 = this.c;
                if (ed4Var2.m != null) {
                    zd4.d("FileLoadOperation " + ed4Var2.r + " removing stream listener " + fd4Var2);
                    ed4Var2.m.remove(fd4Var2);
                    return;
                }
                return;
        }
    }
}
