package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class u46 implements Runnable {
    public final byte a;
    public final y23 b;
    public final String c;

    public u46(y23 y23Var, String str, byte b) {
        this.a = b;
        this.b = y23Var;
        this.c = str;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                Utilities.g.b(new u46(this.b, this.c, (byte) 1));
                return;
            default:
                y23 y23Var = this.b;
                String str = this.c;
                v46 v46Var = (v46) y23Var.c;
                String lowerCase = str.trim().toLowerCase();
                if (lowerCase.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    v46Var.getClass();
                    an.h3(new jn4(v46Var, arrayList, arrayList2, (byte) 29));
                    return;
                }
                ?? r5 = 0;
                String S0 = qo6.D0().S0(lowerCase, true, false);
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
                while (i3 < v46Var.n.w.size()) {
                    yz2 yz2Var = (yz2) v46Var.n.w.get(i3);
                    String lowerCase2 = b03.m(r5, yz2Var.i, yz2Var.j).toLowerCase();
                    String S02 = qo6.D0().S0(lowerCase2, true, r5);
                    if (lowerCase2.equals(S02)) {
                        S02 = null;
                    }
                    int i4 = r5;
                    int i5 = i4;
                    while (true) {
                        if (i4 < i2) {
                            String str2 = strArr[i4];
                            if (lowerCase2.startsWith(str2) || de9.s(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || de9.s(" ", str2, S02)))) {
                                i5 = 1;
                            }
                            if (i5 != 0) {
                                arrayList4.add(an.s0(yz2Var.i, yz2Var.j, str2));
                                arrayList3.add(yz2Var);
                            } else {
                                i4++;
                            }
                        }
                    }
                    i3++;
                    r5 = 0;
                }
                an.h3(new jn4(v46Var, arrayList3, arrayList4, (byte) 29));
                return;
        }
    }
}
