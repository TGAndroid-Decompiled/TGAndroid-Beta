package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class h40 implements Runnable {
    public final byte a = 0;
    public final i40 b;
    public final ArrayList c;
    public final String d;

    public h40(i40 i40Var, String str, ArrayList arrayList) {
        this.b = i40Var;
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
        i40 i40Var = this.b;
        switch (b) {
            case 0:
                i40Var.getClass();
                String lowerCase = str3.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    nm.h3(new h40(i40Var, new ArrayList(), str3));
                    return;
                }
                String S0 = ki6.D0().S0(lowerCase, true, false);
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
                    xa7 xa7Var = (xa7) arrayList.get(i3);
                    int i4 = 0;
                    while (true) {
                        if (i4 < i2) {
                            String str4 = strArr[i4];
                            String M0 = xa7Var.M0();
                            if (M0 != null && M0.length() != 0) {
                                if (M0.toLowerCase().contains(str4)) {
                                    arrayList2.add(xa7Var);
                                } else {
                                    int i5 = xa7Var.D;
                                    TLRPC.Message message = xa7Var.k;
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
                                        arrayList2.add(xa7Var);
                                    }
                                }
                            }
                            i4++;
                        }
                    }
                }
                nm.h3(new h40(i40Var, arrayList2, str3));
                return;
            default:
                j40 j40Var = i40Var.n;
                if (j40Var.p1) {
                    j40Var.o1 = true;
                    i40Var.d = arrayList;
                    i40Var.e = str3;
                    i40Var.f();
                    j40Var.r1.m0(0);
                    g59.q(null, null, 2131747809, new Object[]{str3}, j40Var.v1);
                    return;
                }
                return;
        }
    }

    public h40(i40 i40Var, ArrayList arrayList, String str) {
        this.b = i40Var;
        this.c = arrayList;
        this.d = str;
    }
}
