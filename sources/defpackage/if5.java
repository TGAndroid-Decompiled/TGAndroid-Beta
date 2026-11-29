package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class if5 implements Runnable {
    public final byte a;
    public final kf5 b;
    public final String c;
    public final int d;

    public if5(kf5 kf5Var, String str, int i, byte b) {
        this.a = b;
        this.b = kf5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                kf5 kf5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (kf5Var.e != null) {
                    kf5Var.e = null;
                    hm.c3(new if5(kf5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                kf5 kf5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                kf5Var2.e = null;
                if (!de2.T(kf5Var2.x.P1) && kf5Var2.x.Q1 != null) {
                    arrayList = new ArrayList(kf5Var2.x.Q1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.c(new er6(kf5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    kf5Var2.h = false;
                }
                ky9 ky9Var = kf5Var2.d;
                boolean w = de2.w(3, kf5Var2.x.P1);
                if (de2.T(kf5Var2.x.P1)) {
                    j = kf5Var2.x.P1.id;
                } else {
                    j = 0;
                }
                ky9Var.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
