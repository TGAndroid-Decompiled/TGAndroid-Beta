package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class rp5 implements Runnable {
    public final byte a;
    public final tp5 b;
    public final String c;
    public final int d;

    public rp5(tp5 tp5Var, String str, int i, byte b) {
        this.a = b;
        this.b = tp5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                tp5 tp5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (tp5Var.e != null) {
                    tp5Var.e = null;
                    an.h3(new rp5(tp5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                tp5 tp5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                tp5Var2.e = null;
                if (!yg2.T(tp5Var2.x.O1) && tp5Var2.x.P1 != null) {
                    arrayList = new ArrayList(tp5Var2.x.P1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new n27(tp5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    tp5Var2.h = false;
                }
                oda odaVar = tp5Var2.d;
                boolean w = yg2.w(3, tp5Var2.x.O1);
                if (yg2.T(tp5Var2.x.O1)) {
                    j = tp5Var2.x.O1.id;
                } else {
                    j = 0;
                }
                odaVar.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
