package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class bk5 implements Runnable {
    public final byte a;
    public final dk5 b;
    public final String c;
    public final int d;

    public bk5(dk5 dk5Var, String str, int i, byte b) {
        this.a = b;
        this.b = dk5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                dk5 dk5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (dk5Var.e != null) {
                    dk5Var.e = null;
                    bm.f3(new bk5(dk5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                dk5 dk5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                dk5Var2.e = null;
                if (!bf2.T(dk5Var2.x.L1) && dk5Var2.x.M1 != null) {
                    arrayList = new ArrayList(dk5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new pv6(dk5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    dk5Var2.h = false;
                }
                s4a s4aVar = dk5Var2.d;
                boolean w = bf2.w(3, dk5Var2.x.L1);
                if (bf2.T(dk5Var2.x.L1)) {
                    j = dk5Var2.x.L1.id;
                } else {
                    j = 0;
                }
                s4aVar.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
