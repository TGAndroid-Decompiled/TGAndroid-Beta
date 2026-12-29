package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class gk5 implements Runnable {
    public final byte a;
    public final hk5 b;
    public final String c;
    public final int d;

    public gk5(hk5 hk5Var, String str, int i, byte b) {
        this.a = b;
        this.b = hk5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                hk5 hk5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (hk5Var.e != null) {
                    hk5Var.e = null;
                    nm.h3(new gk5(hk5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                hk5 hk5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                hk5Var2.e = null;
                if (!qe2.T(hk5Var2.x.O1) && hk5Var2.x.P1 != null) {
                    arrayList = new ArrayList(hk5Var2.x.P1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new ww6(hk5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    hk5Var2.h = false;
                }
                q5a q5aVar = hk5Var2.d;
                boolean w = qe2.w(3, hk5Var2.x.O1);
                if (qe2.T(hk5Var2.x.O1)) {
                    j = hk5Var2.x.O1.id;
                } else {
                    j = 0;
                }
                q5aVar.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
