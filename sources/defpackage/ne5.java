package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ne5 implements Runnable {
    public final byte a;
    public final pe5 b;
    public final String c;
    public final int d;

    public ne5(pe5 pe5Var, String str, int i, byte b) {
        this.a = b;
        this.b = pe5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                pe5 pe5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (pe5Var.e != null) {
                    pe5Var.e = null;
                    gl.d3(new ne5(pe5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                pe5 pe5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                pe5Var2.e = null;
                if (!fd2.T(pe5Var2.x.P1) && pe5Var2.x.Q1 != null) {
                    arrayList = new ArrayList(pe5Var2.x.Q1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.c(new kq6(pe5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    pe5Var2.h = false;
                }
                cy9 cy9Var = pe5Var2.d;
                boolean w = fd2.w(3, pe5Var2.x.P1);
                if (fd2.T(pe5Var2.x.P1)) {
                    j = pe5Var2.x.P1.id;
                } else {
                    j = 0;
                }
                cy9Var.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
