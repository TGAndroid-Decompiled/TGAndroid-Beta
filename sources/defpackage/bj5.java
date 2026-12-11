package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class bj5 implements Runnable {
    public final byte a;
    public final dj5 b;
    public final String c;
    public final int d;

    public bj5(dj5 dj5Var, String str, int i, byte b) {
        this.a = b;
        this.b = dj5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                dj5 dj5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (dj5Var.e != null) {
                    dj5Var.e = null;
                    am.f3(new bj5(dj5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                dj5 dj5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                dj5Var2.e = null;
                if (!ve2.T(dj5Var2.x.L1) && dj5Var2.x.M1 != null) {
                    arrayList = new ArrayList(dj5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new ou6(dj5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    dj5Var2.h = false;
                }
                g3a g3aVar = dj5Var2.d;
                boolean w = ve2.w(3, dj5Var2.x.L1);
                if (ve2.T(dj5Var2.x.L1)) {
                    j = dj5Var2.x.L1.id;
                } else {
                    j = 0;
                }
                g3aVar.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
