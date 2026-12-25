package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_saveSecureValue;
import org.telegram.tlgen.TLMethod_account_sendVerifyEmailCode;
import org.telegram.ui.ActionBar.e;
public final class cg8 implements RequestDelegate {
    public final at4 a;
    public final String b;
    public final TLMethod_account_saveSecureValue c;
    public final TLRPC.TL_secureRequiredType d;
    public final TLRPC.TL_secureRequiredType e;
    public final ArrayList f;
    public final ufa g;
    public final ufa h;
    public final ufa i;
    public final ArrayList j;
    public final String k;
    public final String l;
    public final Runnable m;
    public final dg8 n;
    public final TLRPC.TL_inputSecureValue o;
    public final dg8 p;

    public cg8(dg8 dg8Var, at4 at4Var, String str, TLMethod_account_saveSecureValue tLMethod_account_saveSecureValue, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, ArrayList arrayList, ufa ufaVar, ufa ufaVar2, ufa ufaVar3, ArrayList arrayList2, String str2, String str3, Runnable runnable, dg8 dg8Var2, TLRPC.TL_inputSecureValue tL_inputSecureValue) {
        this.p = dg8Var;
        this.a = at4Var;
        this.b = str;
        this.c = tLMethod_account_saveSecureValue;
        this.d = tL_secureRequiredType;
        this.e = tL_secureRequiredType2;
        this.f = arrayList;
        this.g = ufaVar;
        this.h = ufaVar2;
        this.i = ufaVar3;
        this.j = arrayList2;
        this.k = str2;
        this.l = str3;
        this.m = runnable;
        this.n = dg8Var2;
        this.o = tL_inputSecureValue;
    }

    public final void a(final TLRPC.TL_error tL_error, final TLRPC.TL_secureValue tL_secureValue, final TLRPC.TL_secureValue tL_secureValue2) {
        dg8 dg8Var = this.p;
        final boolean z = dg8Var.b;
        final int i = dg8Var.c;
        final at4 at4Var = this.a;
        final String str = this.b;
        final TLMethod_account_saveSecureValue tLMethod_account_saveSecureValue = this.c;
        final TLRPC.TL_secureRequiredType tL_secureRequiredType = this.d;
        final TLRPC.TL_secureRequiredType tL_secureRequiredType2 = this.e;
        final ArrayList arrayList = this.f;
        final ufa ufaVar = this.g;
        final ufa ufaVar2 = this.h;
        final ufa ufaVar3 = this.i;
        final ArrayList arrayList2 = this.j;
        final String str2 = this.k;
        final String str3 = this.l;
        final Runnable runnable = this.m;
        cn.g3(new Runnable() {
            @Override
            public final void run() {
                TLRPC.TL_secureRequiredType tL_secureRequiredType3;
                int i2;
                wg8 wg8Var = cg8.this.p.d;
                TLRPC.TL_error tL_error2 = tL_error;
                String str4 = str;
                if (tL_error2 != null) {
                    at4 at4Var2 = at4Var;
                    if (at4Var2 != null) {
                        at4Var2.h0(tL_error2.text, str4);
                    }
                    i2 = ((e) wg8Var).currentAccount;
                    el.c0(i2, tL_error2, wg8Var, tLMethod_account_saveSecureValue, str4);
                    return;
                }
                boolean z2 = z;
                TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                TLRPC.TL_secureRequiredType tL_secureRequiredType5 = tL_secureRequiredType2;
                if (z2) {
                    if (tL_secureRequiredType4 != null) {
                        wg8Var.S1(tL_secureRequiredType4);
                    } else {
                        wg8Var.S1(tL_secureRequiredType5);
                    }
                } else {
                    wg8Var.S1(tL_secureRequiredType5);
                    wg8Var.S1(tL_secureRequiredType4);
                }
                TLRPC.TL_secureValue tL_secureValue3 = tL_secureValue;
                if (tL_secureValue3 != null) {
                    wg8Var.H.values.add(tL_secureValue3);
                }
                TLRPC.TL_secureValue tL_secureValue4 = tL_secureValue2;
                if (tL_secureValue4 != null) {
                    wg8Var.H.values.add(tL_secureValue4);
                }
                ArrayList arrayList3 = arrayList;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        ufa ufaVar4 = (ufa) arrayList3.get(i3);
                        if (ufaVar4.d != null) {
                            int size2 = tL_secureValue3.files.size();
                            int i4 = 0;
                            while (i4 < size2) {
                                TLRPC.SecureFile secureFile = tL_secureValue3.files.get(i4);
                                if (secureFile instanceof TLRPC.TL_secureFile) {
                                    TLRPC.TL_secureFile tL_secureFile = (TLRPC.TL_secureFile) secureFile;
                                    tL_secureRequiredType3 = tL_secureRequiredType5;
                                    if (Utilities.d(ufaVar4.e, tL_secureFile.secret, 0)) {
                                        dg8.b(ufaVar4, tL_secureFile);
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
                ufa ufaVar5 = ufaVar;
                if (ufaVar5 != null && ufaVar5.d != null) {
                    TLRPC.SecureFile secureFile2 = tL_secureValue3.selfie;
                    if (secureFile2 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile2 = (TLRPC.TL_secureFile) secureFile2;
                        if (Utilities.d(ufaVar5.e, tL_secureFile2.secret, 0)) {
                            dg8.b(ufaVar5, tL_secureFile2);
                        }
                    }
                }
                ufa ufaVar6 = ufaVar2;
                if (ufaVar6 != null && ufaVar6.d != null) {
                    TLRPC.SecureFile secureFile3 = tL_secureValue3.front_side;
                    if (secureFile3 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile3 = (TLRPC.TL_secureFile) secureFile3;
                        if (Utilities.d(ufaVar6.e, tL_secureFile3.secret, 0)) {
                            dg8.b(ufaVar6, tL_secureFile3);
                        }
                    }
                }
                ufa ufaVar7 = ufaVar3;
                if (ufaVar7 != null && ufaVar7.d != null) {
                    TLRPC.SecureFile secureFile4 = tL_secureValue3.reverse_side;
                    if (secureFile4 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile4 = (TLRPC.TL_secureFile) secureFile4;
                        if (Utilities.d(ufaVar7.e, tL_secureFile4.secret, 0)) {
                            dg8.b(ufaVar7, tL_secureFile4);
                        }
                    }
                }
                ArrayList arrayList4 = arrayList2;
                if (arrayList4 != null && !arrayList4.isEmpty()) {
                    int size3 = arrayList4.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        ufa ufaVar8 = (ufa) arrayList4.get(i5);
                        if (ufaVar8.d != null) {
                            int size4 = tL_secureValue3.translation.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size4) {
                                    TLRPC.SecureFile secureFile5 = tL_secureValue3.translation.get(i6);
                                    if (secureFile5 instanceof TLRPC.TL_secureFile) {
                                        TLRPC.TL_secureFile tL_secureFile5 = (TLRPC.TL_secureFile) secureFile5;
                                        if (Utilities.d(ufaVar8.e, tL_secureFile5.secret, 0)) {
                                            dg8.b(ufaVar8, tL_secureFile5);
                                            break;
                                        }
                                    }
                                    i6++;
                                }
                            }
                        }
                    }
                }
                wg8Var.W1(tL_secureRequiredType6, str4, str2, tL_secureRequiredType4, str3, z2, i);
                runnable.run();
            }
        });
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cg8 cg8Var;
        int i;
        int i2;
        wg8 wg8Var = this.p.d;
        if (tL_error != null) {
            boolean equals = tL_error.text.equals("EMAIL_VERIFICATION_NEEDED");
            String str = this.b;
            if (equals) {
                TLMethod_account_sendVerifyEmailCode tLMethod_account_sendVerifyEmailCode = new TLMethod_account_sendVerifyEmailCode();
                tLMethod_account_sendVerifyEmailCode.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                tLMethod_account_sendVerifyEmailCode.email = str;
                i2 = ((e) wg8Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_sendVerifyEmailCode, new gq0(this, this.b, this.e, this.n, this.a, (byte) 12));
                return;
            }
            cg8Var = this;
            if (tL_error.text.equals("PHONE_VERIFICATION_NEEDED")) {
                cn.g3(new m98(cg8Var.a, tL_error, str, (byte) 2));
                return;
            }
        } else {
            cg8Var = this;
            TLRPC.TL_inputSecureValue tL_inputSecureValue = cg8Var.o;
            if (tL_inputSecureValue != null) {
                TLMethod_account_saveSecureValue tLMethod_account_saveSecureValue = new TLMethod_account_saveSecureValue();
                tLMethod_account_saveSecureValue.value = tL_inputSecureValue;
                tLMethod_account_saveSecureValue.secure_secret_id = wg8Var.f1;
                i = ((e) wg8Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_saveSecureValue, new ao7(cg8Var, (TLRPC.TL_secureValue) tLObject, (byte) 4));
                return;
            }
        }
        cg8Var.a(tL_error, (TLRPC.TL_secureValue) tLObject, null);
    }
}
