package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class o30 implements Runnable {
    public final byte a = 0;
    public final p30 b;
    public final ArrayList c;
    public final String d;

    public o30(p30 p30Var, String str, ArrayList arrayList) {
        this.b = p30Var;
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
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                p30Var.getClass();
                String lowerCase = str3.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    bm.f3(new o30(p30Var, new ArrayList(), str3));
                    return;
                }
                String S0 = kh6.D0().S0(lowerCase, true, false);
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
                    pa7 pa7Var = (pa7) arrayList.get(i3);
                    int i4 = 0;
                    while (true) {
                        if (i4 < i2) {
                            String str4 = strArr[i4];
                            String J0 = pa7Var.J0();
                            if (J0 != null && J0.length() != 0) {
                                if (J0.toLowerCase().contains(str4)) {
                                    arrayList2.add(pa7Var);
                                } else {
                                    int i5 = pa7Var.D;
                                    TLRPC.Message message = pa7Var.k;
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
                                        arrayList2.add(pa7Var);
                                    }
                                }
                            }
                            i4++;
                        }
                    }
                }
                bm.f3(new o30(p30Var, arrayList2, str3));
                return;
            default:
                q30 q30Var = p30Var.n;
                if (q30Var.m1) {
                    q30Var.l1 = true;
                    p30Var.d = arrayList;
                    p30Var.e = str3;
                    p30Var.f();
                    q30Var.o1.m0(0);
                    op9.r(null, null, 2131747910, new Object[]{str3}, q30Var.s1);
                    return;
                }
                return;
        }
    }

    public o30(p30 p30Var, ArrayList arrayList, String str) {
        this.b = p30Var;
        this.c = arrayList;
        this.d = str;
    }
}
