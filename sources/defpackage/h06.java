package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class h06 implements Runnable {
    public final byte a;
    public final f42 b;
    public final String c;

    public h06(f42 f42Var, String str, byte b) {
        this.a = b;
        this.b = f42Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        int i;
        String K;
        String str;
        char c;
        ?? r3 = 0;
        switch (this.a) {
            case 0:
                f42 f42Var = this.b;
                String str2 = this.c;
                f42Var.getClass();
                nm.h3(new h06(f42Var, str2, (byte) 1));
                return;
            case 1:
                f42 f42Var2 = this.b;
                String str3 = this.c;
                q5a q5aVar = (q5a) f42Var2.h;
                uu3 uu3Var = ((l06) f42Var2.r).f2;
                if (uu3Var != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu3Var != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                q5aVar.g(str3, true, z, true, z2, 0L, false, 0, 0);
                js3 js3Var = Utilities.g;
                h06 h06Var = new h06(f42Var2, str3, (byte) 2);
                f42Var2.n = h06Var;
                js3Var.b(h06Var);
                return;
            default:
                f42 f42Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = ((l06) f42Var3.r).X1;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    nm.h3(new hz5(f42Var3, new ArrayList(), new ArrayList(), (byte) 4));
                    return;
                }
                String S0 = fj6.D0().S0(lowerCase, true, false);
                S0 = (lowerCase.equals(S0) || S0.length() == 0) ? null : null;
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
                    boolean z3 = tLObject instanceof k2d;
                    if (z3) {
                        k2d k2dVar = (k2d) tLObject;
                        str = jx2.m(r3, k2dVar.first_name, k2dVar.last_name).toLowerCase();
                        K = faf.p(k2dVar);
                    } else {
                        bxb bxbVar = (bxb) tLObject;
                        String str5 = bxbVar.title;
                        K = qe2.K(bxbVar, r3);
                        str = str5;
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
                                    if (z3) {
                                        k2d k2dVar2 = (k2d) tLObject;
                                        arrayList3.add(nm.s0(k2dVar2.first_name, k2dVar2.last_name, str6));
                                    } else {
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
                nm.h3(new hz5(f42Var3, arrayList2, arrayList3, (byte) 4));
                return;
        }
    }
}
