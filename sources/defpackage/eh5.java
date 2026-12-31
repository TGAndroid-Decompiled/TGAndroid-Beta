package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class eh5 implements Runnable {
    public final byte a;
    public final fh5 b;
    public final String c;
    public final int d;

    public eh5(fh5 fh5Var, String str, int i, byte b) {
        this.a = b;
        this.b = fh5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                fh5 fh5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (fh5Var.e != null) {
                    fh5Var.e = null;
                    pm.h3(new eh5(fh5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                fh5 fh5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                fh5Var2.e = null;
                if (!gd2.T(fh5Var2.x.O1) && fh5Var2.x.P1 != null) {
                    arrayList = new ArrayList(fh5Var2.x.P1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new jt6(fh5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    fh5Var2.h = false;
                }
                sz9 sz9Var = fh5Var2.d;
                boolean w = gd2.w(3, fh5Var2.x.O1);
                if (gd2.T(fh5Var2.x.O1)) {
                    j = fh5Var2.x.O1.id;
                } else {
                    j = 0;
                }
                sz9Var.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
