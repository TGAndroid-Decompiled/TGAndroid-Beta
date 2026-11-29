package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class q28 implements RequestDelegate {
    public final do4 a;
    public final String b;
    public final TL_account.saveSecureValue c;
    public final TLRPC.TL_secureRequiredType d;
    public final TLRPC.TL_secureRequiredType e;
    public final ArrayList f;
    public final h1a g;
    public final h1a h;
    public final h1a i;
    public final ArrayList j;
    public final String k;
    public final String l;
    public final Runnable m;
    public final r28 n;
    public final TLRPC.TL_inputSecureValue o;
    public final r28 p;

    public q28(r28 r28Var, do4 do4Var, String str, TL_account.saveSecureValue savesecurevalue, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, ArrayList arrayList, h1a h1aVar, h1a h1aVar2, h1a h1aVar3, ArrayList arrayList2, String str2, String str3, Runnable runnable, r28 r28Var2, TLRPC.TL_inputSecureValue tL_inputSecureValue) {
        this.p = r28Var;
        this.a = do4Var;
        this.b = str;
        this.c = savesecurevalue;
        this.d = tL_secureRequiredType;
        this.e = tL_secureRequiredType2;
        this.f = arrayList;
        this.g = h1aVar;
        this.h = h1aVar2;
        this.i = h1aVar3;
        this.j = arrayList2;
        this.k = str2;
        this.l = str3;
        this.m = runnable;
        this.n = r28Var2;
        this.o = tL_inputSecureValue;
    }

    public final void a(final TLRPC.TL_error tL_error, final TLRPC.TL_secureValue tL_secureValue, final TLRPC.TL_secureValue tL_secureValue2) {
        r28 r28Var = this.p;
        final boolean z = r28Var.b;
        final int i = r28Var.c;
        final do4 do4Var = this.a;
        final String str = this.b;
        final TL_account.saveSecureValue savesecurevalue = this.c;
        final TLRPC.TL_secureRequiredType tL_secureRequiredType = this.d;
        final TLRPC.TL_secureRequiredType tL_secureRequiredType2 = this.e;
        final ArrayList arrayList = this.f;
        final h1a h1aVar = this.g;
        final h1a h1aVar2 = this.h;
        final h1a h1aVar3 = this.i;
        final ArrayList arrayList2 = this.j;
        final String str2 = this.k;
        final String str3 = this.l;
        final Runnable runnable = this.m;
        hm.c3(new Runnable() {
            @Override
            public final void run() {
                TLRPC.TL_secureRequiredType tL_secureRequiredType3;
                int i2;
                j38 j38Var = q28.this.p.d;
                TLRPC.TL_error tL_error2 = tL_error;
                String str4 = str;
                if (tL_error2 != null) {
                    do4 do4Var2 = do4Var;
                    if (do4Var2 != null) {
                        do4Var2.b0(tL_error2.text, str4);
                    }
                    i2 = ((e) j38Var).currentAccount;
                    jk.c0(i2, tL_error2, j38Var, savesecurevalue, str4);
                    return;
                }
                boolean z2 = z;
                TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                TLRPC.TL_secureRequiredType tL_secureRequiredType5 = tL_secureRequiredType2;
                if (z2) {
                    if (tL_secureRequiredType4 != null) {
                        j38Var.K1(tL_secureRequiredType4);
                    } else {
                        j38Var.K1(tL_secureRequiredType5);
                    }
                } else {
                    j38Var.K1(tL_secureRequiredType5);
                    j38Var.K1(tL_secureRequiredType4);
                }
                TLRPC.TL_secureValue tL_secureValue3 = tL_secureValue;
                if (tL_secureValue3 != null) {
                    j38Var.E.values.add(tL_secureValue3);
                }
                TLRPC.TL_secureValue tL_secureValue4 = tL_secureValue2;
                if (tL_secureValue4 != null) {
                    j38Var.E.values.add(tL_secureValue4);
                }
                ArrayList arrayList3 = arrayList;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        h1a h1aVar4 = (h1a) arrayList3.get(i3);
                        if (h1aVar4.d != null) {
                            int size2 = tL_secureValue3.files.size();
                            int i4 = 0;
                            while (i4 < size2) {
                                TLRPC.SecureFile secureFile = tL_secureValue3.files.get(i4);
                                if (secureFile instanceof TLRPC.TL_secureFile) {
                                    TLRPC.TL_secureFile tL_secureFile = (TLRPC.TL_secureFile) secureFile;
                                    tL_secureRequiredType3 = tL_secureRequiredType5;
                                    if (Utilities.d(h1aVar4.e, tL_secureFile.secret, 0)) {
                                        r28.b(h1aVar4, tL_secureFile);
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
                h1a h1aVar5 = h1aVar;
                if (h1aVar5 != null && h1aVar5.d != null) {
                    TLRPC.SecureFile secureFile2 = tL_secureValue3.selfie;
                    if (secureFile2 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile2 = (TLRPC.TL_secureFile) secureFile2;
                        if (Utilities.d(h1aVar5.e, tL_secureFile2.secret, 0)) {
                            r28.b(h1aVar5, tL_secureFile2);
                        }
                    }
                }
                h1a h1aVar6 = h1aVar2;
                if (h1aVar6 != null && h1aVar6.d != null) {
                    TLRPC.SecureFile secureFile3 = tL_secureValue3.front_side;
                    if (secureFile3 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile3 = (TLRPC.TL_secureFile) secureFile3;
                        if (Utilities.d(h1aVar6.e, tL_secureFile3.secret, 0)) {
                            r28.b(h1aVar6, tL_secureFile3);
                        }
                    }
                }
                h1a h1aVar7 = h1aVar3;
                if (h1aVar7 != null && h1aVar7.d != null) {
                    TLRPC.SecureFile secureFile4 = tL_secureValue3.reverse_side;
                    if (secureFile4 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile4 = (TLRPC.TL_secureFile) secureFile4;
                        if (Utilities.d(h1aVar7.e, tL_secureFile4.secret, 0)) {
                            r28.b(h1aVar7, tL_secureFile4);
                        }
                    }
                }
                ArrayList arrayList4 = arrayList2;
                if (arrayList4 != null && !arrayList4.isEmpty()) {
                    int size3 = arrayList4.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        h1a h1aVar8 = (h1a) arrayList4.get(i5);
                        if (h1aVar8.d != null) {
                            int size4 = tL_secureValue3.translation.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size4) {
                                    TLRPC.SecureFile secureFile5 = tL_secureValue3.translation.get(i6);
                                    if (secureFile5 instanceof TLRPC.TL_secureFile) {
                                        TLRPC.TL_secureFile tL_secureFile5 = (TLRPC.TL_secureFile) secureFile5;
                                        if (Utilities.d(h1aVar8.e, tL_secureFile5.secret, 0)) {
                                            r28.b(h1aVar8, tL_secureFile5);
                                            break;
                                        }
                                    }
                                    i6++;
                                }
                            }
                        }
                    }
                }
                j38Var.O1(tL_secureRequiredType6, str4, str2, tL_secureRequiredType4, str3, z2, i);
                runnable.run();
            }
        });
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        q28 q28Var;
        int i;
        int i2;
        j38 j38Var = this.p.d;
        if (tL_error != null) {
            boolean equals = tL_error.text.equals("EMAIL_VERIFICATION_NEEDED");
            String str = this.b;
            if (equals) {
                TL_account.sendVerifyEmailCode sendverifyemailcode = new TL_account.sendVerifyEmailCode();
                sendverifyemailcode.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                sendverifyemailcode.email = str;
                i2 = ((e) j38Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(sendverifyemailcode, new io0(this, this.b, this.e, this.n, this.a, (byte) 12));
                return;
            }
            q28Var = this;
            if (tL_error.text.equals("PHONE_VERIFICATION_NEEDED")) {
                hm.c3(new kf7(q28Var.a, tL_error, str, (byte) 18));
                return;
            }
        } else {
            q28Var = this;
            TLRPC.TL_inputSecureValue tL_inputSecureValue = q28Var.o;
            if (tL_inputSecureValue != null) {
                TL_account.saveSecureValue savesecurevalue = new TL_account.saveSecureValue();
                savesecurevalue.value = tL_inputSecureValue;
                savesecurevalue.secure_secret_id = j38Var.c1;
                i = ((e) j38Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(savesecurevalue, new un7(q28Var, (TLRPC.TL_secureValue) tLObject, (byte) 2));
                return;
            }
        }
        q28Var.a(tL_error, (TLRPC.TL_secureValue) tLObject, null);
    }
}
