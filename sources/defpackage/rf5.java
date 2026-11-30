package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class rf5 implements Runnable {
    public final byte a;
    public final tf5 b;
    public final String c;
    public final int d;

    public rf5(tf5 tf5Var, String str, int i, byte b) {
        this.a = b;
        this.b = tf5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                tf5 tf5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (tf5Var.e != null) {
                    tf5Var.e = null;
                    hl.d3(new rf5(tf5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                tf5 tf5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                tf5Var2.e = null;
                if (!gd2.T(tf5Var2.x.P1) && tf5Var2.x.Q1 != null) {
                    arrayList = new ArrayList(tf5Var2.x.Q1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.c(new nr6(tf5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    tf5Var2.h = false;
                }
                jz9 jz9Var = tf5Var2.d;
                boolean w = gd2.w(3, tf5Var2.x.P1);
                if (gd2.T(tf5Var2.x.P1)) {
                    j = tf5Var2.x.P1.id;
                } else {
                    j = 0;
                }
                jz9Var.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
