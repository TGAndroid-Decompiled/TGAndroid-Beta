package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class sh5 implements Runnable {
    public final byte a;
    public final uh5 b;
    public final String c;
    public final int d;

    public sh5(uh5 uh5Var, String str, int i, byte b) {
        this.a = b;
        this.b = uh5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                uh5 uh5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (uh5Var.e != null) {
                    uh5Var.e = null;
                    pl.e3(new sh5(uh5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                uh5 uh5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                uh5Var2.e = null;
                if (!ne2.T(uh5Var2.x.L1) && uh5Var2.x.M1 != null) {
                    arrayList = new ArrayList(uh5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new pt6(uh5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    uh5Var2.h = false;
                }
                j2a j2aVar = uh5Var2.d;
                boolean w = ne2.w(3, uh5Var2.x.L1);
                if (ne2.T(uh5Var2.x.L1)) {
                    j = uh5Var2.x.L1.id;
                } else {
                    j = 0;
                }
                j2aVar.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
