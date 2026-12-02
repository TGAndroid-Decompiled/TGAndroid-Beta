package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class jh5 implements Runnable {
    public final byte a;
    public final lh5 b;
    public final String c;
    public final int d;

    public jh5(lh5 lh5Var, String str, int i, byte b) {
        this.a = b;
        this.b = lh5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                lh5 lh5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (lh5Var.e != null) {
                    lh5Var.e = null;
                    ol.d3(new jh5(lh5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                lh5 lh5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                lh5Var2.e = null;
                if (!ne2.T(lh5Var2.x.L1) && lh5Var2.x.M1 != null) {
                    arrayList = new ArrayList(lh5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.c(new et6(lh5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    lh5Var2.h = false;
                }
                c1a c1aVar = lh5Var2.d;
                boolean w = ne2.w(3, lh5Var2.x.L1);
                if (ne2.T(lh5Var2.x.L1)) {
                    j = lh5Var2.x.L1.id;
                } else {
                    j = 0;
                }
                c1aVar.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
