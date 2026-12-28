package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class gz5 implements Runnable {
    public final byte a;
    public final d03 b;
    public final String c;

    public gz5(d03 d03Var, String str, byte b) {
        this.a = b;
        this.b = d03Var;
        this.c = str;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                Utilities.g.b(new gz5(this.b, this.c, (byte) 1));
                return;
            default:
                d03 d03Var = this.b;
                String str = this.c;
                hz5 hz5Var = (hz5) d03Var.c;
                String lowerCase = str.trim().toLowerCase();
                if (lowerCase.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    hz5Var.getClass();
                    nm.h3(new rj4(hz5Var, arrayList, arrayList2, (byte) 29));
                    return;
                }
                ?? r5 = 0;
                String S0 = ki6.D0().S0(lowerCase, true, false);
                if (lowerCase.equals(S0) || S0.isEmpty()) {
                    S0 = null;
                }
                if (S0 != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                int i2 = i + 1;
                String[] strArr = new String[i2];
                strArr[0] = lowerCase;
                if (S0 != null) {
                    strArr[1] = S0;
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i3 = 0;
                while (i3 < hz5Var.n.w.size()) {
                    ex2 ex2Var = (ex2) hz5Var.n.w.get(i3);
                    String lowerCase2 = hx2.m(r5, ex2Var.i, ex2Var.j).toLowerCase();
                    String S02 = ki6.D0().S0(lowerCase2, true, r5);
                    if (lowerCase2.equals(S02)) {
                        S02 = null;
                    }
                    int i4 = r5;
                    int i5 = i4;
                    while (true) {
                        if (i4 < i2) {
                            String str2 = strArr[i4];
                            if (lowerCase2.startsWith(str2) || g59.s(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || g59.s(" ", str2, S02)))) {
                                i5 = 1;
                            }
                            if (i5 != 0) {
                                arrayList4.add(nm.s0(ex2Var.i, ex2Var.j, str2));
                                arrayList3.add(ex2Var);
                            } else {
                                i4++;
                            }
                        }
                    }
                    i3++;
                    r5 = 0;
                }
                nm.h3(new rj4(hz5Var, arrayList3, arrayList4, (byte) 29));
                return;
        }
    }
}
