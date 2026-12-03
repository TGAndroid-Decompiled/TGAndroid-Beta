package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class kh5 implements Runnable {
    public final byte a;
    public final mh5 b;
    public final String c;
    public final int d;

    public kh5(mh5 mh5Var, String str, int i, byte b) {
        this.a = b;
        this.b = mh5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                mh5 mh5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (mh5Var.e != null) {
                    mh5Var.e = null;
                    pl.e3(new kh5(mh5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                mh5 mh5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                mh5Var2.e = null;
                if (!oe2.T(mh5Var2.x.L1) && mh5Var2.x.M1 != null) {
                    arrayList = new ArrayList(mh5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new ft6(mh5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    mh5Var2.h = false;
                }
                c1a c1aVar = mh5Var2.d;
                boolean w = oe2.w(3, mh5Var2.x.L1);
                if (oe2.T(mh5Var2.x.L1)) {
                    j = mh5Var2.x.L1.id;
                } else {
                    j = 0;
                }
                c1aVar.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
