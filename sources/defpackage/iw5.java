package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class iw5 implements Runnable {
    public final byte a;
    public final f03 b;
    public final String c;

    public iw5(f03 f03Var, String str, byte b) {
        this.a = b;
        this.b = f03Var;
        this.c = str;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                Utilities.g.b(new iw5(this.b, this.c, (byte) 1));
                return;
            default:
                f03 f03Var = this.b;
                String str = this.c;
                jw5 jw5Var = (jw5) f03Var.c;
                String lowerCase = str.trim().toLowerCase();
                if (lowerCase.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    jw5Var.getClass();
                    pl.e3(new ai4(jw5Var, arrayList, arrayList2, (byte) 28));
                    return;
                }
                ?? r5 = 0;
                String S0 = ag6.D0().S0(lowerCase, true, false);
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
                while (i3 < jw5Var.n.w.size()) {
                    fx2 fx2Var = (fx2) jw5Var.n.w.get(i3);
                    String lowerCase2 = ix2.m(r5, fx2Var.i, fx2Var.j).toLowerCase();
                    String S02 = ag6.D0().S0(lowerCase2, true, r5);
                    if (lowerCase2.equals(S02)) {
                        S02 = null;
                    }
                    int i4 = r5;
                    int i5 = i4;
                    while (true) {
                        if (i4 < i2) {
                            String str2 = strArr[i4];
                            if (lowerCase2.startsWith(str2) || io9.s(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || io9.s(" ", str2, S02)))) {
                                i5 = 1;
                            }
                            if (i5 != 0) {
                                arrayList4.add(pl.s0(fx2Var.i, fx2Var.j, str2));
                                arrayList3.add(fx2Var);
                            } else {
                                i4++;
                            }
                        }
                    }
                    i3++;
                    r5 = 0;
                }
                pl.e3(new ai4(jw5Var, arrayList3, arrayList4, (byte) 28));
                return;
        }
    }
}
