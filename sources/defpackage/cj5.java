package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class cj5 implements Runnable {
    public final byte a;
    public final ej5 b;
    public final String c;
    public final int d;

    public cj5(ej5 ej5Var, String str, int i, byte b) {
        this.a = b;
        this.b = ej5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                ej5 ej5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (ej5Var.e != null) {
                    ej5Var.e = null;
                    bm.f3(new cj5(ej5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                ej5 ej5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                ej5Var2.e = null;
                if (!we2.T(ej5Var2.x.L1) && ej5Var2.x.M1 != null) {
                    arrayList = new ArrayList(ej5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new av6(ej5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    ej5Var2.h = false;
                }
                p3a p3aVar = ej5Var2.d;
                boolean w = we2.w(3, ej5Var2.x.L1);
                if (we2.T(ej5Var2.x.L1)) {
                    j = ej5Var2.x.L1.id;
                } else {
                    j = 0;
                }
                p3aVar.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
