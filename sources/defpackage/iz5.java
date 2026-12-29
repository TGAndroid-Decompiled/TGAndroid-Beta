package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class iz5 implements Runnable {
    public final byte a;
    public final f03 b;
    public final String c;

    public iz5(f03 f03Var, String str, byte b) {
        this.a = b;
        this.b = f03Var;
        this.c = str;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                Utilities.g.b(new iz5(this.b, this.c, (byte) 1));
                return;
            default:
                f03 f03Var = this.b;
                String str = this.c;
                jz5 jz5Var = (jz5) f03Var.c;
                String lowerCase = str.trim().toLowerCase();
                if (lowerCase.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    jz5Var.getClass();
                    nm.h3(new hz5(jz5Var, arrayList, arrayList2, (byte) 0));
                    return;
                }
                String S0 = fj6.D0().S0(lowerCase, true, false);
                S0 = (lowerCase.equals(S0) || S0.isEmpty()) ? null : null;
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
                for (int i3 = 0; i3 < jz5Var.n.w.size(); i3++) {
                    gx2 gx2Var = (gx2) jz5Var.n.w.get(i3);
                    String lowerCase2 = jx2.m(0, gx2Var.i, gx2Var.j).toLowerCase();
                    String S02 = fj6.D0().S0(lowerCase2, true, false);
                    if (lowerCase2.equals(S02)) {
                        S02 = null;
                    }
                    int i4 = 0;
                    boolean z = false;
                    while (true) {
                        if (i4 < i2) {
                            String str2 = strArr[i4];
                            if (lowerCase2.startsWith(str2) || y69.s(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || y69.s(" ", str2, S02)))) {
                                z = true;
                            }
                            if (z) {
                                arrayList4.add(nm.s0(gx2Var.i, gx2Var.j, str2));
                                arrayList3.add(gx2Var);
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                nm.h3(new hz5(jz5Var, arrayList3, arrayList4, (byte) 0));
                return;
        }
    }
}
