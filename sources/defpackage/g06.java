package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class g06 implements Runnable {
    public final byte a;
    public final e42 b;
    public final String c;

    public g06(e42 e42Var, String str, byte b) {
        this.a = b;
        this.b = e42Var;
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
                e42 e42Var = this.b;
                String str2 = this.c;
                e42Var.getClass();
                nm.h3(new g06(e42Var, str2, (byte) 1));
                return;
            case 1:
                e42 e42Var2 = this.b;
                String str3 = this.c;
                v3a v3aVar = (v3a) e42Var2.h;
                tu3 tu3Var = ((k06) e42Var2.r).f2;
                if (tu3Var != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (tu3Var != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                v3aVar.g(str3, true, z, true, z2, 0L, false, 0, 0);
                is3 is3Var = Utilities.g;
                g06 g06Var = new g06(e42Var2, str3, (byte) 2);
                e42Var2.n = g06Var;
                is3Var.b(g06Var);
                return;
            default:
                e42 e42Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = ((k06) e42Var3.r).X1;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    nm.h3(new oz5(e42Var3, new ArrayList(), new ArrayList(), (byte) 3));
                    return;
                }
                String S0 = ki6.D0().S0(lowerCase, true, false);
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
                    boolean z3 = tLObject instanceof qzc;
                    if (z3) {
                        qzc qzcVar = (qzc) tLObject;
                        str = hx2.m(r3, qzcVar.first_name, qzcVar.last_name).toLowerCase();
                        K = n6f.p(qzcVar);
                    } else {
                        tub tubVar = (tub) tLObject;
                        String str5 = tubVar.title;
                        K = pe2.K(tubVar, r3);
                        str = str5;
                    }
                    String S02 = ki6.D0().S0(str, true, r3);
                    if (str.equals(S02)) {
                        S02 = null;
                    }
                    char c2 = r3;
                    int i4 = r3;
                    while (true) {
                        if (i4 < i2) {
                            String str6 = strArr[i4];
                            if (!str.startsWith(str6) && !g59.s(" ", str6, str) && (S02 == null || (!S02.startsWith(str6) && !g59.s(" ", str6, S02)))) {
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
                                        qzc qzcVar2 = (qzc) tLObject;
                                        arrayList3.add(nm.s0(qzcVar2.first_name, qzcVar2.last_name, str6));
                                    } else {
                                        arrayList3.add(nm.s0(((tub) tLObject).title, null, str6));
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
                nm.h3(new oz5(e42Var3, arrayList2, arrayList3, (byte) 3));
                return;
        }
    }
}
