package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class to5 implements Runnable {
    public final byte a;
    public final vo5 b;
    public final String c;
    public final int d;

    public to5(vo5 vo5Var, String str, int i, byte b) {
        this.a = b;
        this.b = vo5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                vo5 vo5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (vo5Var.e != null) {
                    vo5Var.e = null;
                    cm.f3(new to5(vo5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                vo5 vo5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                vo5Var2.e = null;
                if (!dg2.T(vo5Var2.x.O1) && vo5Var2.x.P1 != null) {
                    arrayList = new ArrayList(vo5Var2.x.P1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new i17(vo5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    vo5Var2.h = false;
                }
                ica icaVar = vo5Var2.d;
                boolean w = dg2.w(3, vo5Var2.x.O1);
                if (dg2.T(vo5Var2.x.O1)) {
                    j = vo5Var2.x.O1.id;
                } else {
                    j = 0;
                }
                icaVar.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
