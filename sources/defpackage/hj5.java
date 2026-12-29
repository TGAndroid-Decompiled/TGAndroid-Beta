package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class hj5 implements Runnable {
    public final byte a;
    public final jj5 b;
    public final String c;

    public hj5(jj5 jj5Var, String str, byte b) {
        this.a = b;
        this.b = jj5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z;
        int i;
        String K;
        String str;
        char c;
        ?? r3 = 0;
        switch (this.a) {
            case 0:
                jj5 jj5Var = this.b;
                String str2 = this.c;
                jj5Var.getClass();
                nm.h3(new hj5(jj5Var, str2, (byte) 1));
                return;
            case 1:
                jj5 jj5Var2 = this.b;
                String str3 = this.c;
                q5a q5aVar = jj5Var2.f;
                lj5 lj5Var = jj5Var2.M;
                if (!lj5Var.S && !lj5Var.T) {
                    z = false;
                } else {
                    z = true;
                }
                q5aVar.g(str3, true, z, true, false, 0L, false, 0, 0);
                js3 js3Var = Utilities.g;
                hj5 hj5Var = new hj5(jj5Var2, str3, (byte) 2);
                jj5Var2.h = hj5Var;
                js3Var.b(hj5Var);
                return;
            default:
                jj5 jj5Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = jj5Var3.r;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.isEmpty()) {
                    nm.h3(new oj4(jj5Var3, new ArrayList(), new ArrayList(), (byte) 24));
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
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    TLObject tLObject = (TLObject) arrayList.get(i3);
                    boolean z2 = tLObject instanceof k2d;
                    if (z2) {
                        k2d k2dVar = (k2d) tLObject;
                        str = jx2.m(r3, k2dVar.first_name, k2dVar.last_name).toLowerCase();
                        K = faf.p(k2dVar);
                    } else if (tLObject instanceof bxb) {
                        bxb bxbVar = (bxb) tLObject;
                        String str5 = bxbVar.title;
                        K = qe2.K(bxbVar, r3);
                        str = str5;
                    } else {
                        i3++;
                        r3 = 0;
                    }
                    String S02 = fj6.D0().S0(str, true, r3);
                    if (str.equals(S02)) {
                        S02 = null;
                    }
                    char c2 = r3;
                    int i4 = r3;
                    while (true) {
                        if (i4 < i2) {
                            String str6 = strArr[i4];
                            if (!str.startsWith(str6) && !y69.s(" ", str6, str) && (S02 == null || (!S02.startsWith(str6) && !y69.s(" ", str6, S02)))) {
                                if (K != null && K.startsWith(str6)) {
                                    c = 2;
                                } else {
                                    c = c2;
                                }
                            } else {
                                c = 1;
                            }
                            if (c != 0) {
                                if (c == 1) {
                                    if (z2) {
                                        k2d k2dVar2 = (k2d) tLObject;
                                        arrayList3.add(nm.s0(k2dVar2.first_name, k2dVar2.last_name, str6));
                                    } else if (tLObject instanceof bxb) {
                                        arrayList3.add(nm.s0(((bxb) tLObject).title, null, str6));
                                    }
                                } else {
                                    arrayList3.add(nm.s0(h50.i("@", K), null, "@" + str6));
                                }
                                arrayList2.add(tLObject);
                            } else {
                                c2 = c;
                                i4++;
                            }
                        }
                    }
                    i3++;
                    r3 = 0;
                }
                nm.h3(new oj4(jj5Var3, arrayList2, arrayList3, (byte) 24));
                return;
        }
    }
}
