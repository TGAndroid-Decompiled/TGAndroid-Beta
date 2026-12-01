package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class pg5 implements Runnable {
    public final byte a;
    public final rg5 b;
    public final String c;
    public final int d;

    public pg5(rg5 rg5Var, String str, int i, byte b) {
        this.a = b;
        this.b = rg5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                rg5 rg5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (rg5Var.e != null) {
                    rg5Var.e = null;
                    gl.d3(new pg5(rg5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                rg5 rg5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                rg5Var2.e = null;
                if (!ae2.T(rg5Var2.x.L1) && rg5Var2.x.M1 != null) {
                    arrayList = new ArrayList(rg5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.c(new ls6(rg5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    rg5Var2.h = false;
                }
                l0a l0aVar = rg5Var2.d;
                boolean w = ae2.w(3, rg5Var2.x.L1);
                if (ae2.T(rg5Var2.x.L1)) {
                    j = rg5Var2.x.L1.id;
                } else {
                    j = 0;
                }
                l0aVar.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
