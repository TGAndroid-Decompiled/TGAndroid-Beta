package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class c56 implements Runnable {
    public final byte a;
    public final g33 b;
    public final String c;

    public c56(g33 g33Var, String str, byte b) {
        this.a = b;
        this.b = g33Var;
        this.c = str;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                Utilities.g.b(new c56(this.b, this.c, (byte) 1));
                return;
            default:
                g33 g33Var = this.b;
                String str = this.c;
                d56 d56Var = (d56) g33Var.c;
                String lowerCase = str.trim().toLowerCase();
                if (lowerCase.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    d56Var.getClass();
                    cn.g3(new qn4(d56Var, arrayList, arrayList2, (byte) 29));
                    return;
                }
                ?? r5 = 0;
                String S0 = xo6.D0().S0(lowerCase, true, false);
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
                while (i3 < d56Var.n.w.size()) {
                    g03 g03Var = (g03) d56Var.n.w.get(i3);
                    String lowerCase2 = j03.m(r5, g03Var.i, g03Var.j).toLowerCase();
                    String S02 = xo6.D0().S0(lowerCase2, true, r5);
                    if (lowerCase2.equals(S02)) {
                        S02 = null;
                    }
                    int i4 = r5;
                    int i5 = i4;
                    while (true) {
                        if (i4 < i2) {
                            String str2 = strArr[i4];
                            if (lowerCase2.startsWith(str2) || dg9.t(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || dg9.t(" ", str2, S02)))) {
                                i5 = 1;
                            }
                            if (i5 != 0) {
                                arrayList4.add(cn.s0(g03Var.i, g03Var.j, str2));
                                arrayList3.add(g03Var);
                            } else {
                                i4++;
                            }
                        }
                    }
                    i3++;
                    r5 = 0;
                }
                cn.g3(new qn4(d56Var, arrayList3, arrayList4, (byte) 29));
                return;
        }
    }
}
