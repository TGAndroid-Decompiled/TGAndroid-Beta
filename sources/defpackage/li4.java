package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class li4 implements Runnable {
    public final byte a;
    public final ui4 b;
    public final vi4 c;

    public li4(ui4 ui4Var, vi4 vi4Var, byte b) {
        this.a = b;
        this.b = ui4Var;
        this.c = vi4Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ui4 ui4Var = this.b;
                vi4 vi4Var = this.c;
                ArrayList arrayList = ui4Var.m;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    ui4Var.m = arrayList;
                }
                if (vi4Var != null && !arrayList.contains(vi4Var)) {
                    ui4Var.m.add(vi4Var);
                }
                if (!ui4Var.m.isEmpty()) {
                    Utilities.d.a(ui4Var.f1);
                }
                if (vi4Var != null && ui4Var.Y != 1 && ui4Var.Y != 0) {
                    vi4Var.a();
                    return;
                }
                return;
            default:
                ui4 ui4Var2 = this.b;
                vi4 vi4Var2 = this.c;
                if (ui4Var2.m != null) {
                    pj4.d("FileLoadOperation " + ui4Var2.r + " removing stream listener " + vi4Var2);
                    ui4Var2.m.remove(vi4Var2);
                    return;
                }
                return;
        }
    }
}
