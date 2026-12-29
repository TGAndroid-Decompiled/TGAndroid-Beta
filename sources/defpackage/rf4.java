package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class rf4 implements Runnable {
    public final byte a;
    public final ag4 b;
    public final bg4 c;

    public rf4(ag4 ag4Var, bg4 bg4Var, byte b) {
        this.a = b;
        this.b = ag4Var;
        this.c = bg4Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ag4 ag4Var = this.b;
                bg4 bg4Var = this.c;
                ArrayList arrayList = ag4Var.n;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    ag4Var.n = arrayList;
                }
                if (bg4Var != null && !arrayList.contains(bg4Var)) {
                    ag4Var.n.add(bg4Var);
                }
                if (!ag4Var.n.isEmpty()) {
                    Utilities.d.a(ag4Var.c1);
                }
                if (bg4Var != null && ag4Var.X != 1 && ag4Var.X != 0) {
                    bg4Var.a();
                    return;
                }
                return;
            default:
                ag4 ag4Var2 = this.b;
                bg4 bg4Var2 = this.c;
                if (ag4Var2.n != null) {
                    ug4.d("FileLoadOperation " + ag4Var2.r + " removing stream listener " + bg4Var2);
                    ag4Var2.n.remove(bg4Var2);
                    return;
                }
                return;
        }
    }
}
