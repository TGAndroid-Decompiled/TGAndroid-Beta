package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class og5 implements Runnable {
    public final byte a;
    public final qg5 b;
    public final String c;
    public final int d;

    public og5(qg5 qg5Var, String str, int i, byte b) {
        this.a = b;
        this.b = qg5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                qg5 qg5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (qg5Var.e != null) {
                    qg5Var.e = null;
                    gl.d3(new og5(qg5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                qg5 qg5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                qg5Var2.e = null;
                if (!ae2.T(qg5Var2.x.L1) && qg5Var2.x.M1 != null) {
                    arrayList = new ArrayList(qg5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.c(new ks6(qg5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    qg5Var2.h = false;
                }
                m0a m0aVar = qg5Var2.d;
                boolean w = ae2.w(3, qg5Var2.x.L1);
                if (ae2.T(qg5Var2.x.L1)) {
                    j = qg5Var2.x.L1.id;
                } else {
                    j = 0;
                }
                m0aVar.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
