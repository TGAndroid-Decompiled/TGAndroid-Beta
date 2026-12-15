package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class n30 implements Runnable {
    public final byte a = 0;
    public final o30 b;
    public final ArrayList c;
    public final String d;

    public n30(o30 o30Var, String str, ArrayList arrayList) {
        this.b = o30Var;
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
        o30 o30Var = this.b;
        switch (b) {
            case 0:
                o30Var.getClass();
                String lowerCase = str3.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    bm.f3(new n30(o30Var, new ArrayList(), str3));
                    return;
                }
                String S0 = hi6.D0().S0(lowerCase, true, false);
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
                    ab7 ab7Var = (ab7) arrayList.get(i3);
                    int i4 = 0;
                    while (true) {
                        if (i4 < i2) {
                            String str4 = strArr[i4];
                            String J0 = ab7Var.J0();
                            if (J0 != null && J0.length() != 0) {
                                if (J0.toLowerCase().contains(str4)) {
                                    arrayList2.add(ab7Var);
                                } else {
                                    int i5 = ab7Var.D;
                                    TLRPC.Message message = ab7Var.k;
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
                                        arrayList2.add(ab7Var);
                                    }
                                }
                            }
                            i4++;
                        }
                    }
                }
                bm.f3(new n30(o30Var, arrayList2, str3));
                return;
            default:
                p30 p30Var = o30Var.n;
                if (p30Var.m1) {
                    p30Var.l1 = true;
                    o30Var.d = arrayList;
                    o30Var.e = str3;
                    o30Var.f();
                    p30Var.o1.m0(0);
                    ps9.q(null, null, 2131747886, new Object[]{str3}, p30Var.s1);
                    return;
                }
                return;
        }
    }

    public n30(o30 o30Var, ArrayList arrayList, String str) {
        this.b = o30Var;
        this.c = arrayList;
        this.d = str;
    }
}
