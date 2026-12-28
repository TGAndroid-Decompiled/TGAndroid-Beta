package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class fj5 implements Runnable {
    public final byte a;
    public final hj5 b;
    public final String c;

    public fj5(hj5 hj5Var, String str, byte b) {
        this.a = b;
        this.b = hj5Var;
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
                hj5 hj5Var = this.b;
                String str2 = this.c;
                hj5Var.getClass();
                nm.h3(new fj5(hj5Var, str2, (byte) 1));
                return;
            case 1:
                hj5 hj5Var2 = this.b;
                String str3 = this.c;
                v3a v3aVar = hj5Var2.f;
                jj5 jj5Var = hj5Var2.M;
                if (!jj5Var.S && !jj5Var.T) {
                    z = false;
                } else {
                    z = true;
                }
                v3aVar.g(str3, true, z, true, false, 0L, false, 0, 0);
                is3 is3Var = Utilities.g;
                fj5 fj5Var = new fj5(hj5Var2, str3, (byte) 2);
                hj5Var2.h = fj5Var;
                is3Var.b(fj5Var);
                return;
            default:
                hj5 hj5Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = hj5Var3.r;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.isEmpty()) {
                    nm.h3(new rj4(hj5Var3, new ArrayList(), new ArrayList(), (byte) 23));
                    return;
                }
                String S0 = ki6.D0().S0(lowerCase, true, false);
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
                    boolean z2 = tLObject instanceof qzc;
                    if (z2) {
                        qzc qzcVar = (qzc) tLObject;
                        str = hx2.m(r3, qzcVar.first_name, qzcVar.last_name).toLowerCase();
                        K = n6f.p(qzcVar);
                    } else if (tLObject instanceof tub) {
                        tub tubVar = (tub) tLObject;
                        String str5 = tubVar.title;
                        K = pe2.K(tubVar, r3);
                        str = str5;
                    } else {
                        i3++;
                        r3 = 0;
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
                                    if (z2) {
                                        qzc qzcVar2 = (qzc) tLObject;
                                        arrayList3.add(nm.s0(qzcVar2.first_name, qzcVar2.last_name, str6));
                                    } else if (tLObject instanceof tub) {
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
                nm.h3(new rj4(hj5Var3, arrayList2, arrayList3, (byte) 23));
                return;
        }
    }
}
