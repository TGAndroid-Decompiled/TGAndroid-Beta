package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class mk5 implements Runnable {
    public final byte a;
    public final ok5 b;
    public final String c;
    public final int d;

    public mk5(ok5 ok5Var, String str, int i, byte b) {
        this.a = b;
        this.b = ok5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                ok5 ok5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (ok5Var.e != null) {
                    ok5Var.e = null;
                    bm.g3(new mk5(ok5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                ok5 ok5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                ok5Var2.e = null;
                if (!bf2.T(ok5Var2.x.L1) && ok5Var2.x.M1 != null) {
                    arrayList = new ArrayList(ok5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new rw6(ok5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    ok5Var2.h = false;
                }
                m6a m6aVar = ok5Var2.d;
                boolean w = bf2.w(3, ok5Var2.x.L1);
                if (bf2.T(ok5Var2.x.L1)) {
                    j = ok5Var2.x.L1.id;
                } else {
                    j = 0;
                }
                m6aVar.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
