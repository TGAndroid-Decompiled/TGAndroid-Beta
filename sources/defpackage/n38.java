package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class n38 implements RequestDelegate {
    public final wn4 a;
    public final String b;
    public final TL_account.saveSecureValue c;
    public final TLRPC.TL_secureRequiredType d;
    public final TLRPC.TL_secureRequiredType e;
    public final ArrayList f;
    public final g2a g;
    public final g2a h;
    public final g2a i;
    public final ArrayList j;
    public final String k;
    public final String l;
    public final Runnable m;
    public final o38 n;
    public final TLRPC.TL_inputSecureValue o;
    public final o38 p;

    public n38(o38 o38Var, wn4 wn4Var, String str, TL_account.saveSecureValue savesecurevalue, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, ArrayList arrayList, g2a g2aVar, g2a g2aVar2, g2a g2aVar3, ArrayList arrayList2, String str2, String str3, Runnable runnable, o38 o38Var2, TLRPC.TL_inputSecureValue tL_inputSecureValue) {
        this.p = o38Var;
        this.a = wn4Var;
        this.b = str;
        this.c = savesecurevalue;
        this.d = tL_secureRequiredType;
        this.e = tL_secureRequiredType2;
        this.f = arrayList;
        this.g = g2aVar;
        this.h = g2aVar2;
        this.i = g2aVar3;
        this.j = arrayList2;
        this.k = str2;
        this.l = str3;
        this.m = runnable;
        this.n = o38Var2;
        this.o = tL_inputSecureValue;
    }

    public final void a(final TLRPC.TL_error tL_error, final TLRPC.TL_secureValue tL_secureValue, final TLRPC.TL_secureValue tL_secureValue2) {
        o38 o38Var = this.p;
        final boolean z = o38Var.b;
        final int i = o38Var.c;
        final wn4 wn4Var = this.a;
        final String str = this.b;
        final TL_account.saveSecureValue savesecurevalue = this.c;
        final TLRPC.TL_secureRequiredType tL_secureRequiredType = this.d;
        final TLRPC.TL_secureRequiredType tL_secureRequiredType2 = this.e;
        final ArrayList arrayList = this.f;
        final g2a g2aVar = this.g;
        final g2a g2aVar2 = this.h;
        final g2a g2aVar3 = this.i;
        final ArrayList arrayList2 = this.j;
        final String str2 = this.k;
        final String str3 = this.l;
        final Runnable runnable = this.m;
        hl.d3(new Runnable() {
            @Override
            public final void run() {
                TLRPC.TL_secureRequiredType tL_secureRequiredType3;
                int i2;
                g48 g48Var = n38.this.p.d;
                TLRPC.TL_error tL_error2 = tL_error;
                String str4 = str;
                if (tL_error2 != null) {
                    wn4 wn4Var2 = wn4Var;
                    if (wn4Var2 != null) {
                        wn4Var2.Z(tL_error2.text, str4);
                    }
                    i2 = ((e) g48Var).currentAccount;
                    jj.c0(i2, tL_error2, g48Var, savesecurevalue, str4);
                    return;
                }
                boolean z2 = z;
                TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                TLRPC.TL_secureRequiredType tL_secureRequiredType5 = tL_secureRequiredType2;
                if (z2) {
                    if (tL_secureRequiredType4 != null) {
                        g48Var.J1(tL_secureRequiredType4);
                    } else {
                        g48Var.J1(tL_secureRequiredType5);
                    }
                } else {
                    g48Var.J1(tL_secureRequiredType5);
                    g48Var.J1(tL_secureRequiredType4);
                }
                TLRPC.TL_secureValue tL_secureValue3 = tL_secureValue;
                if (tL_secureValue3 != null) {
                    g48Var.E.values.add(tL_secureValue3);
                }
                TLRPC.TL_secureValue tL_secureValue4 = tL_secureValue2;
                if (tL_secureValue4 != null) {
                    g48Var.E.values.add(tL_secureValue4);
                }
                ArrayList arrayList3 = arrayList;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        g2a g2aVar4 = (g2a) arrayList3.get(i3);
                        if (g2aVar4.d != null) {
                            int size2 = tL_secureValue3.files.size();
                            int i4 = 0;
                            while (i4 < size2) {
                                TLRPC.SecureFile secureFile = tL_secureValue3.files.get(i4);
                                if (secureFile instanceof TLRPC.TL_secureFile) {
                                    TLRPC.TL_secureFile tL_secureFile = (TLRPC.TL_secureFile) secureFile;
                                    tL_secureRequiredType3 = tL_secureRequiredType5;
                                    if (Utilities.d(g2aVar4.e, tL_secureFile.secret, 0)) {
                                        o38.b(g2aVar4, tL_secureFile);
                                        break;
                                    }
                                } else {
                                    tL_secureRequiredType3 = tL_secureRequiredType5;
                                }
                                i4++;
                                tL_secureRequiredType5 = tL_secureRequiredType3;
                            }
                        }
                        tL_secureRequiredType3 = tL_secureRequiredType5;
                        i3++;
                        tL_secureRequiredType5 = tL_secureRequiredType3;
                    }
                }
                TLRPC.TL_secureRequiredType tL_secureRequiredType6 = tL_secureRequiredType5;
                g2a g2aVar5 = g2aVar;
                if (g2aVar5 != null && g2aVar5.d != null) {
                    TLRPC.SecureFile secureFile2 = tL_secureValue3.selfie;
                    if (secureFile2 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile2 = (TLRPC.TL_secureFile) secureFile2;
                        if (Utilities.d(g2aVar5.e, tL_secureFile2.secret, 0)) {
                            o38.b(g2aVar5, tL_secureFile2);
                        }
                    }
                }
                g2a g2aVar6 = g2aVar2;
                if (g2aVar6 != null && g2aVar6.d != null) {
                    TLRPC.SecureFile secureFile3 = tL_secureValue3.front_side;
                    if (secureFile3 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile3 = (TLRPC.TL_secureFile) secureFile3;
                        if (Utilities.d(g2aVar6.e, tL_secureFile3.secret, 0)) {
                            o38.b(g2aVar6, tL_secureFile3);
                        }
                    }
                }
                g2a g2aVar7 = g2aVar3;
                if (g2aVar7 != null && g2aVar7.d != null) {
                    TLRPC.SecureFile secureFile4 = tL_secureValue3.reverse_side;
                    if (secureFile4 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile4 = (TLRPC.TL_secureFile) secureFile4;
                        if (Utilities.d(g2aVar7.e, tL_secureFile4.secret, 0)) {
                            o38.b(g2aVar7, tL_secureFile4);
                        }
                    }
                }
                ArrayList arrayList4 = arrayList2;
                if (arrayList4 != null && !arrayList4.isEmpty()) {
                    int size3 = arrayList4.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        g2a g2aVar8 = (g2a) arrayList4.get(i5);
                        if (g2aVar8.d != null) {
                            int size4 = tL_secureValue3.translation.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size4) {
                                    TLRPC.SecureFile secureFile5 = tL_secureValue3.translation.get(i6);
                                    if (secureFile5 instanceof TLRPC.TL_secureFile) {
                                        TLRPC.TL_secureFile tL_secureFile5 = (TLRPC.TL_secureFile) secureFile5;
                                        if (Utilities.d(g2aVar8.e, tL_secureFile5.secret, 0)) {
                                            o38.b(g2aVar8, tL_secureFile5);
                                            break;
                                        }
                                    }
                                    i6++;
                                }
                            }
                        }
                    }
                }
                g48Var.N1(tL_secureRequiredType6, str4, str2, tL_secureRequiredType4, str3, z2, i);
                runnable.run();
            }
        });
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        n38 n38Var;
        int i;
        int i2;
        g48 g48Var = this.p.d;
        if (tL_error != null) {
            boolean equals = tL_error.text.equals("EMAIL_VERIFICATION_NEEDED");
            String str = this.b;
            if (equals) {
                TL_account.sendVerifyEmailCode sendverifyemailcode = new TL_account.sendVerifyEmailCode();
                sendverifyemailcode.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                sendverifyemailcode.email = str;
                i2 = ((e) g48Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(sendverifyemailcode, new in0(this, this.b, this.e, this.n, this.a, (byte) 13));
                return;
            }
            n38Var = this;
            if (tL_error.text.equals("PHONE_VERIFICATION_NEEDED")) {
                hl.d3(new qf7(n38Var.a, tL_error, str, (byte) 23));
                return;
            }
        } else {
            n38Var = this;
            TLRPC.TL_inputSecureValue tL_inputSecureValue = n38Var.o;
            if (tL_inputSecureValue != null) {
                TL_account.saveSecureValue savesecurevalue = new TL_account.saveSecureValue();
                savesecurevalue.value = tL_inputSecureValue;
                savesecurevalue.secure_secret_id = g48Var.c1;
                i = ((e) g48Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(savesecurevalue, new bo7(n38Var, (TLRPC.TL_secureValue) tLObject, (byte) 2));
                return;
            }
        }
        n38Var.a(tL_error, (TLRPC.TL_secureValue) tLObject, null);
    }
}
