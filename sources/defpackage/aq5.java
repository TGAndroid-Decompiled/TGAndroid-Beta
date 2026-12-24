package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class aq5 implements Runnable {
    public final byte a;
    public final cq5 b;
    public final String c;
    public final int d;

    public aq5(cq5 cq5Var, String str, int i, byte b) {
        this.a = b;
        this.b = cq5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                cq5 cq5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (cq5Var.e != null) {
                    cq5Var.e = null;
                    cn.g3(new aq5(cq5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                cq5 cq5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                cq5Var2.e = null;
                if (!hh2.T(cq5Var2.x.O1) && cq5Var2.x.P1 != null) {
                    arrayList = new ArrayList(cq5Var2.x.P1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new u27(cq5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    cq5Var2.h = false;
                }
                wda wdaVar = cq5Var2.d;
                boolean w = hh2.w(3, cq5Var2.x.O1);
                if (hh2.T(cq5Var2.x.O1)) {
                    j = cq5Var2.x.O1.id;
                } else {
                    j = 0;
                }
                wdaVar.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
