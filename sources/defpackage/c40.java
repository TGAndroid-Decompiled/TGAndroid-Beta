package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class c40 implements Runnable {
    public final byte a = 0;
    public final d40 b;
    public final ArrayList c;
    public final String d;

    public c40(d40 d40Var, String str, ArrayList arrayList) {
        this.b = d40Var;
        this.d = str;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        int i;
        TLRPC.Document document;
        boolean z;
        String str;
        byte b = this.a;
        String str2 = null;
        String str3 = this.d;
        ArrayList arrayList = this.c;
        d40 d40Var = this.b;
        switch (b) {
            case 0:
                d40Var.getClass();
                String lowerCase = str3.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    pm.h3(new c40(d40Var, new ArrayList(), str3));
                    return;
                }
                String S0 = rf6.D0().S0(lowerCase, true, false);
                if (!lowerCase.equals(S0) && S0.length() != 0) {
                    str2 = S0;
                }
                if (str2 != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                int i2 = i + 1;
                String[] strArr = new String[i2];
                strArr[0] = lowerCase;
                if (str2 != null) {
                    strArr[1] = str2;
                }
                ArrayList arrayList2 = new ArrayList();
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    z77 z77Var = (z77) arrayList.get(i3);
                    int i4 = 0;
                    while (true) {
                        if (i4 < i2) {
                            String str4 = strArr[i4];
                            String M0 = z77Var.M0();
                            if (M0 != null && M0.length() != 0) {
                                if (M0.toLowerCase().contains(str4)) {
                                    arrayList2.add(z77Var);
                                } else {
                                    int i5 = z77Var.D;
                                    fac facVar = z77Var.k;
                                    if (i5 == 0) {
                                        document = facVar.media.webpage.document;
                                    } else {
                                        document = facVar.media.document;
                                    }
                                    int i6 = 0;
                                    while (true) {
                                        if (i6 < document.attributes.size()) {
                                            jvb jvbVar = document.attributes.get(i6);
                                            if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                                                String str5 = jvbVar.performer;
                                                if (str5 != null) {
                                                    z = str5.toLowerCase().contains(str4);
                                                } else {
                                                    z = false;
                                                }
                                                if (!z && (str = jvbVar.title) != null) {
                                                    z = str.toLowerCase().contains(str4);
                                                }
                                            } else {
                                                i6++;
                                            }
                                        } else {
                                            z = false;
                                        }
                                    }
                                    if (z) {
                                        arrayList2.add(z77Var);
                                    }
                                }
                            }
                            i4++;
                        }
                    }
                }
                pm.h3(new c40(d40Var, arrayList2, str3));
                return;
            default:
                e40 e40Var = d40Var.n;
                if (e40Var.p1) {
                    e40Var.o1 = true;
                    d40Var.d = arrayList;
                    d40Var.e = str3;
                    d40Var.f();
                    e40Var.r1.m0(0);
                    dd8.p(null, null, 2131747776, new Object[]{str3}, e40Var.v1);
                    return;
                }
                return;
        }
    }

    public c40(d40 d40Var, ArrayList arrayList, String str) {
        this.b = d40Var;
        this.c = arrayList;
        this.d = str;
    }
}
