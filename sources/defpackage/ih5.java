package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ih5 implements Runnable {
    public final byte a;
    public final kh5 b;
    public final String c;
    public final int d;

    public ih5(kh5 kh5Var, String str, int i, byte b) {
        this.a = b;
        this.b = kh5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                kh5 kh5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (kh5Var.e != null) {
                    kh5Var.e = null;
                    ol.d3(new ih5(kh5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                kh5 kh5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                kh5Var2.e = null;
                if (!ne2.T(kh5Var2.x.L1) && kh5Var2.x.M1 != null) {
                    arrayList = new ArrayList(kh5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.c(new dt6(kh5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    kh5Var2.h = false;
                }
                b1a b1aVar = kh5Var2.d;
                boolean w = ne2.w(3, kh5Var2.x.L1);
                if (ne2.T(kh5Var2.x.L1)) {
                    j = kh5Var2.x.L1.id;
                } else {
                    j = 0;
                }
                b1aVar.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
