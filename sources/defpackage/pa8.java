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
public final class pa8 implements RequestDelegate {
    public final xq4 a;
    public final String b;
    public final TLMethod_account_saveSecureValue c;
    public final TLRPC.TL_secureRequiredType d;
    public final TLRPC.TL_secureRequiredType e;
    public final ArrayList f;
    public final i9a g;
    public final i9a h;
    public final i9a i;
    public final ArrayList j;
    public final String k;
    public final String l;
    public final Runnable m;
    public final qa8 n;
    public final TLRPC.TL_inputSecureValue o;
    public final qa8 p;

    public pa8(qa8 qa8Var, xq4 xq4Var, String str, TLMethod_account_saveSecureValue tLMethod_account_saveSecureValue, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, ArrayList arrayList, i9a i9aVar, i9a i9aVar2, i9a i9aVar3, ArrayList arrayList2, String str2, String str3, Runnable runnable, qa8 qa8Var2, TLRPC.TL_inputSecureValue tL_inputSecureValue) {
        this.p = qa8Var;
        this.a = xq4Var;
        this.b = str;
        this.c = tLMethod_account_saveSecureValue;
        this.d = tL_secureRequiredType;
        this.e = tL_secureRequiredType2;
        this.f = arrayList;
        this.g = i9aVar;
        this.h = i9aVar2;
        this.i = i9aVar3;
        this.j = arrayList2;
        this.k = str2;
        this.l = str3;
        this.m = runnable;
        this.n = qa8Var2;
        this.o = tL_inputSecureValue;
    }

    public final void a(final TLRPC.TL_error tL_error, final TLRPC.TL_secureValue tL_secureValue, final TLRPC.TL_secureValue tL_secureValue2) {
        qa8 qa8Var = this.p;
        final boolean z = qa8Var.b;
        final int i = qa8Var.c;
        final xq4 xq4Var = this.a;
        final String str = this.b;
        final TLMethod_account_saveSecureValue tLMethod_account_saveSecureValue = this.c;
        final TLRPC.TL_secureRequiredType tL_secureRequiredType = this.d;
        final TLRPC.TL_secureRequiredType tL_secureRequiredType2 = this.e;
        final ArrayList arrayList = this.f;
        final i9a i9aVar = this.g;
        final i9a i9aVar2 = this.h;
        final i9a i9aVar3 = this.i;
        final ArrayList arrayList2 = this.j;
        final String str2 = this.k;
        final String str3 = this.l;
        final Runnable runnable = this.m;
        bm.g3(new Runnable() {
            @Override
            public final void run() {
                TLRPC.TL_secureRequiredType tL_secureRequiredType3;
                int i2;
                jb8 jb8Var = pa8.this.p.d;
                TLRPC.TL_error tL_error2 = tL_error;
                String str4 = str;
                if (tL_error2 != null) {
                    xq4 xq4Var2 = xq4Var;
                    if (xq4Var2 != null) {
                        xq4Var2.j0(tL_error2.text, str4);
                    }
                    i2 = ((e) jb8Var).currentAccount;
                    dk.c0(i2, tL_error2, jb8Var, tLMethod_account_saveSecureValue, str4);
                    return;
                }
                boolean z2 = z;
                TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                TLRPC.TL_secureRequiredType tL_secureRequiredType5 = tL_secureRequiredType2;
                if (z2) {
                    if (tL_secureRequiredType4 != null) {
                        jb8Var.L1(tL_secureRequiredType4);
                    } else {
                        jb8Var.L1(tL_secureRequiredType5);
                    }
                } else {
                    jb8Var.L1(tL_secureRequiredType5);
                    jb8Var.L1(tL_secureRequiredType4);
                }
                TLRPC.TL_secureValue tL_secureValue3 = tL_secureValue;
                if (tL_secureValue3 != null) {
                    jb8Var.E.values.add(tL_secureValue3);
                }
                TLRPC.TL_secureValue tL_secureValue4 = tL_secureValue2;
                if (tL_secureValue4 != null) {
                    jb8Var.E.values.add(tL_secureValue4);
                }
                ArrayList arrayList3 = arrayList;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        i9a i9aVar4 = (i9a) arrayList3.get(i3);
                        if (i9aVar4.d != null) {
                            int size2 = tL_secureValue3.files.size();
                            int i4 = 0;
                            while (i4 < size2) {
                                TLRPC.SecureFile secureFile = tL_secureValue3.files.get(i4);
                                if (secureFile instanceof TLRPC.TL_secureFile) {
                                    TLRPC.TL_secureFile tL_secureFile = (TLRPC.TL_secureFile) secureFile;
                                    tL_secureRequiredType3 = tL_secureRequiredType5;
                                    if (Utilities.d(i9aVar4.e, tL_secureFile.secret, 0)) {
                                        qa8.b(i9aVar4, tL_secureFile);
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
                i9a i9aVar5 = i9aVar;
                if (i9aVar5 != null && i9aVar5.d != null) {
                    TLRPC.SecureFile secureFile2 = tL_secureValue3.selfie;
                    if (secureFile2 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile2 = (TLRPC.TL_secureFile) secureFile2;
                        if (Utilities.d(i9aVar5.e, tL_secureFile2.secret, 0)) {
                            qa8.b(i9aVar5, tL_secureFile2);
                        }
                    }
                }
                i9a i9aVar6 = i9aVar2;
                if (i9aVar6 != null && i9aVar6.d != null) {
                    TLRPC.SecureFile secureFile3 = tL_secureValue3.front_side;
                    if (secureFile3 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile3 = (TLRPC.TL_secureFile) secureFile3;
                        if (Utilities.d(i9aVar6.e, tL_secureFile3.secret, 0)) {
                            qa8.b(i9aVar6, tL_secureFile3);
                        }
                    }
                }
                i9a i9aVar7 = i9aVar3;
                if (i9aVar7 != null && i9aVar7.d != null) {
                    TLRPC.SecureFile secureFile4 = tL_secureValue3.reverse_side;
                    if (secureFile4 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile4 = (TLRPC.TL_secureFile) secureFile4;
                        if (Utilities.d(i9aVar7.e, tL_secureFile4.secret, 0)) {
                            qa8.b(i9aVar7, tL_secureFile4);
                        }
                    }
                }
                ArrayList arrayList4 = arrayList2;
                if (arrayList4 != null && !arrayList4.isEmpty()) {
                    int size3 = arrayList4.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        i9a i9aVar8 = (i9a) arrayList4.get(i5);
                        if (i9aVar8.d != null) {
                            int size4 = tL_secureValue3.translation.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size4) {
                                    TLRPC.SecureFile secureFile5 = tL_secureValue3.translation.get(i6);
                                    if (secureFile5 instanceof TLRPC.TL_secureFile) {
                                        TLRPC.TL_secureFile tL_secureFile5 = (TLRPC.TL_secureFile) secureFile5;
                                        if (Utilities.d(i9aVar8.e, tL_secureFile5.secret, 0)) {
                                            qa8.b(i9aVar8, tL_secureFile5);
                                            break;
                                        }
                                    }
                                    i6++;
                                }
                            }
                        }
                    }
                }
                jb8Var.P1(tL_secureRequiredType6, str4, str2, tL_secureRequiredType4, str3, z2, i);
                runnable.run();
            }
        });
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pa8 pa8Var;
        int i;
        int i2;
        jb8 jb8Var = this.p.d;
        if (tL_error != null) {
            boolean equals = tL_error.text.equals("EMAIL_VERIFICATION_NEEDED");
            String str = this.b;
            if (equals) {
                TLMethod_account_sendVerifyEmailCode tLMethod_account_sendVerifyEmailCode = new TLMethod_account_sendVerifyEmailCode();
                tLMethod_account_sendVerifyEmailCode.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                tLMethod_account_sendVerifyEmailCode.email = str;
                i2 = ((e) jb8Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_sendVerifyEmailCode, new po0(this, this.b, this.e, this.n, this.a, (byte) 12));
                return;
            }
            pa8Var = this;
            if (tL_error.text.equals("PHONE_VERIFICATION_NEEDED")) {
                bm.g3(new w38(pa8Var.a, tL_error, str, (byte) 2));
                return;
            }
        } else {
            pa8Var = this;
            TLRPC.TL_inputSecureValue tL_inputSecureValue = pa8Var.o;
            if (tL_inputSecureValue != null) {
                TLMethod_account_saveSecureValue tLMethod_account_saveSecureValue = new TLMethod_account_saveSecureValue();
                tLMethod_account_saveSecureValue.value = tL_inputSecureValue;
                tLMethod_account_saveSecureValue.secure_secret_id = jb8Var.c1;
                i = ((e) jb8Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_saveSecureValue, new ze7(pa8Var, (TLRPC.TL_secureValue) tLObject, (byte) 5));
                return;
            }
        }
        pa8Var.a(tL_error, (TLRPC.TL_secureValue) tLObject, null);
    }
}
