package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class q20 implements Runnable {
    public final byte a = 0;
    public final r20 b;
    public final ArrayList c;
    public final String d;

    public q20(r20 r20Var, String str, ArrayList arrayList) {
        this.b = r20Var;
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
        r20 r20Var = this.b;
        switch (b) {
            case 0:
                r20Var.getClass();
                String lowerCase = str3.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    gl.d3(new q20(r20Var, new ArrayList(), str3));
                    return;
                }
                String S0 = ue6.D0().S0(lowerCase, true, false);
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
                            String I0 = z77Var.I0();
                            if (I0 != null && I0.length() != 0) {
                                if (I0.toLowerCase().contains(str4)) {
                                    arrayList2.add(z77Var);
                                } else {
                                    int i5 = z77Var.D;
                                    TLRPC.Message message = z77Var.k;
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
                                        arrayList2.add(z77Var);
                                    }
                                }
                            }
                            i4++;
                        }
                    }
                }
                gl.d3(new q20(r20Var, arrayList2, str3));
                return;
            default:
                s20 s20Var = r20Var.n;
                if (s20Var.m1) {
                    s20Var.l1 = true;
                    r20Var.d = arrayList;
                    r20Var.e = str3;
                    r20Var.f();
                    s20Var.o1.m0(0);
                    nm9.q(null, null, 2131747958, new Object[]{str3}, s20Var.s1);
                    return;
                }
                return;
        }
    }

    public q20(r20 r20Var, ArrayList arrayList, String str) {
        this.b = r20Var;
        this.c = arrayList;
        this.d = str;
    }
}
