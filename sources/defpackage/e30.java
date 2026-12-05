package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class e30 implements Runnable {
    public final byte a = 0;
    public final f30 b;
    public final ArrayList c;
    public final String d;

    public e30(f30 f30Var, String str, ArrayList arrayList) {
        this.b = f30Var;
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
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                f30Var.getClass();
                String lowerCase = str3.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    pl.e3(new e30(f30Var, new ArrayList(), str3));
                    return;
                }
                String S0 = ag6.D0().S0(lowerCase, true, false);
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
                    e97 e97Var = (e97) arrayList.get(i3);
                    int i4 = 0;
                    while (true) {
                        if (i4 < i2) {
                            String str4 = strArr[i4];
                            String J0 = e97Var.J0();
                            if (J0 != null && J0.length() != 0) {
                                if (J0.toLowerCase().contains(str4)) {
                                    arrayList2.add(e97Var);
                                } else {
                                    int i5 = e97Var.D;
                                    TLRPC.Message message = e97Var.k;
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
                                        arrayList2.add(e97Var);
                                    }
                                }
                            }
                            i4++;
                        }
                    }
                }
                pl.e3(new e30(f30Var, arrayList2, str3));
                return;
            default:
                g30 g30Var = f30Var.n;
                if (g30Var.m1) {
                    g30Var.l1 = true;
                    f30Var.d = arrayList;
                    f30Var.e = str3;
                    f30Var.f();
                    g30Var.o1.m0(0);
                    io9.q(null, null, 2131747918, new Object[]{str3}, g30Var.s1);
                    return;
                }
                return;
        }
    }

    public e30(f30 f30Var, ArrayList arrayList, String str) {
        this.b = f30Var;
        this.c = arrayList;
        this.d = str;
    }
}
