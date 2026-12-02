package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class d30 implements Runnable {
    public final byte a = 0;
    public final e30 b;
    public final ArrayList c;
    public final String d;

    public d30(e30 e30Var, String str, ArrayList arrayList) {
        this.b = e30Var;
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
        e30 e30Var = this.b;
        switch (b) {
            case 0:
                e30Var.getClass();
                String lowerCase = str3.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    ol.d3(new d30(e30Var, new ArrayList(), str3));
                    return;
                }
                String S0 = pf6.D0().S0(lowerCase, true, false);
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
                    t87 t87Var = (t87) arrayList.get(i3);
                    int i4 = 0;
                    while (true) {
                        if (i4 < i2) {
                            String str4 = strArr[i4];
                            String I0 = t87Var.I0();
                            if (I0 != null && I0.length() != 0) {
                                if (I0.toLowerCase().contains(str4)) {
                                    arrayList2.add(t87Var);
                                } else {
                                    int i5 = t87Var.D;
                                    TLRPC.Message message = t87Var.k;
                                    if (i5 == 0) {
                                        document = message.media.webpage.document;
                                    } else {
                                        document = message.media.document;
                                    }
                                    int i6 = 0;
                                    while (true) {
                                        if (i6 < document.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i6);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                                String str5 = documentAttribute.performer;
                                                if (str5 != null) {
                                                    z = str5.toLowerCase().contains(str4);
                                                } else {
                                                    z = false;
                                                }
                                                if (!z && (str = documentAttribute.title) != null) {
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
                                        arrayList2.add(t87Var);
                                    }
                                }
                            }
                            i4++;
                        }
                    }
                }
                ol.d3(new d30(e30Var, arrayList2, str3));
                return;
            default:
                f30 f30Var = e30Var.n;
                if (f30Var.m1) {
                    f30Var.l1 = true;
                    e30Var.d = arrayList;
                    e30Var.e = str3;
                    e30Var.f();
                    f30Var.o1.m0(0);
                    dn9.r(null, null, 2131747958, new Object[]{str3}, f30Var.s1);
                    return;
                }
                return;
        }
    }

    public d30(e30 e30Var, ArrayList arrayList, String str) {
        this.b = e30Var;
        this.c = arrayList;
        this.d = str;
    }
}
