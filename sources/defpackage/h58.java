package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class h58 implements RequestDelegate {
    public final up4 a;
    public final String b;
    public final TL_account.saveSecureValue c;
    public final TLRPC.TL_secureRequiredType d;
    public final TLRPC.TL_secureRequiredType e;
    public final ArrayList f;
    public final z3a g;
    public final z3a h;
    public final z3a i;
    public final ArrayList j;
    public final String k;
    public final String l;
    public final Runnable m;
    public final i58 n;
    public final TLRPC.TL_inputSecureValue o;
    public final i58 p;

    public h58(i58 i58Var, up4 up4Var, String str, TL_account.saveSecureValue savesecurevalue, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, ArrayList arrayList, z3a z3aVar, z3a z3aVar2, z3a z3aVar3, ArrayList arrayList2, String str2, String str3, Runnable runnable, i58 i58Var2, TLRPC.TL_inputSecureValue tL_inputSecureValue) {
        this.p = i58Var;
        this.a = up4Var;
        this.b = str;
        this.c = savesecurevalue;
        this.d = tL_secureRequiredType;
        this.e = tL_secureRequiredType2;
        this.f = arrayList;
        this.g = z3aVar;
        this.h = z3aVar2;
        this.i = z3aVar3;
        this.j = arrayList2;
        this.k = str2;
        this.l = str3;
        this.m = runnable;
        this.n = i58Var2;
        this.o = tL_inputSecureValue;
    }

    public final void a(final TLRPC.TL_error tL_error, final TLRPC.TL_secureValue tL_secureValue, final TLRPC.TL_secureValue tL_secureValue2) {
        i58 i58Var = this.p;
        final boolean z = i58Var.b;
        final int i = i58Var.c;
        final up4 up4Var = this.a;
        final String str = this.b;
        final TL_account.saveSecureValue savesecurevalue = this.c;
        final TLRPC.TL_secureRequiredType tL_secureRequiredType = this.d;
        final TLRPC.TL_secureRequiredType tL_secureRequiredType2 = this.e;
        final ArrayList arrayList = this.f;
        final z3a z3aVar = this.g;
        final z3a z3aVar2 = this.h;
        final z3a z3aVar3 = this.i;
        final ArrayList arrayList2 = this.j;
        final String str2 = this.k;
        final String str3 = this.l;
        final Runnable runnable = this.m;
        pl.e3(new Runnable() {
            @Override
            public final void run() {
                TLRPC.TL_secureRequiredType tL_secureRequiredType3;
                int i2;
                b68 b68Var = h58.this.p.d;
                TLRPC.TL_error tL_error2 = tL_error;
                String str4 = str;
                if (tL_error2 != null) {
                    up4 up4Var2 = up4Var;
                    if (up4Var2 != null) {
                        up4Var2.b0(tL_error2.text, str4);
                    }
                    i2 = ((e) b68Var).currentAccount;
                    rj.c0(i2, tL_error2, b68Var, savesecurevalue, str4);
                    return;
                }
                boolean z2 = z;
                TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                TLRPC.TL_secureRequiredType tL_secureRequiredType5 = tL_secureRequiredType2;
                if (z2) {
                    if (tL_secureRequiredType4 != null) {
                        b68Var.K1(tL_secureRequiredType4);
                    } else {
                        b68Var.K1(tL_secureRequiredType5);
                    }
                } else {
                    b68Var.K1(tL_secureRequiredType5);
                    b68Var.K1(tL_secureRequiredType4);
                }
                TLRPC.TL_secureValue tL_secureValue3 = tL_secureValue;
                if (tL_secureValue3 != null) {
                    b68Var.E.values.add(tL_secureValue3);
                }
                TLRPC.TL_secureValue tL_secureValue4 = tL_secureValue2;
                if (tL_secureValue4 != null) {
                    b68Var.E.values.add(tL_secureValue4);
                }
                ArrayList arrayList3 = arrayList;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        z3a z3aVar4 = (z3a) arrayList3.get(i3);
                        if (z3aVar4.d != null) {
                            int size2 = tL_secureValue3.files.size();
                            int i4 = 0;
                            while (i4 < size2) {
                                TLRPC.SecureFile secureFile = tL_secureValue3.files.get(i4);
                                if (secureFile instanceof TLRPC.TL_secureFile) {
                                    TLRPC.TL_secureFile tL_secureFile = (TLRPC.TL_secureFile) secureFile;
                                    tL_secureRequiredType3 = tL_secureRequiredType5;
                                    if (Utilities.d(z3aVar4.e, tL_secureFile.secret, 0)) {
                                        i58.b(z3aVar4, tL_secureFile);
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
                z3a z3aVar5 = z3aVar;
                if (z3aVar5 != null && z3aVar5.d != null) {
                    TLRPC.SecureFile secureFile2 = tL_secureValue3.selfie;
                    if (secureFile2 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile2 = (TLRPC.TL_secureFile) secureFile2;
                        if (Utilities.d(z3aVar5.e, tL_secureFile2.secret, 0)) {
                            i58.b(z3aVar5, tL_secureFile2);
                        }
                    }
                }
                z3a z3aVar6 = z3aVar2;
                if (z3aVar6 != null && z3aVar6.d != null) {
                    TLRPC.SecureFile secureFile3 = tL_secureValue3.front_side;
                    if (secureFile3 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile3 = (TLRPC.TL_secureFile) secureFile3;
                        if (Utilities.d(z3aVar6.e, tL_secureFile3.secret, 0)) {
                            i58.b(z3aVar6, tL_secureFile3);
                        }
                    }
                }
                z3a z3aVar7 = z3aVar3;
                if (z3aVar7 != null && z3aVar7.d != null) {
                    TLRPC.SecureFile secureFile4 = tL_secureValue3.reverse_side;
                    if (secureFile4 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile4 = (TLRPC.TL_secureFile) secureFile4;
                        if (Utilities.d(z3aVar7.e, tL_secureFile4.secret, 0)) {
                            i58.b(z3aVar7, tL_secureFile4);
                        }
                    }
                }
                ArrayList arrayList4 = arrayList2;
                if (arrayList4 != null && !arrayList4.isEmpty()) {
                    int size3 = arrayList4.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        z3a z3aVar8 = (z3a) arrayList4.get(i5);
                        if (z3aVar8.d != null) {
                            int size4 = tL_secureValue3.translation.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size4) {
                                    TLRPC.SecureFile secureFile5 = tL_secureValue3.translation.get(i6);
                                    if (secureFile5 instanceof TLRPC.TL_secureFile) {
                                        TLRPC.TL_secureFile tL_secureFile5 = (TLRPC.TL_secureFile) secureFile5;
                                        if (Utilities.d(z3aVar8.e, tL_secureFile5.secret, 0)) {
                                            i58.b(z3aVar8, tL_secureFile5);
                                            break;
                                        }
                                    }
                                    i6++;
                                }
                            }
                        }
                    }
                }
                b68Var.O1(tL_secureRequiredType6, str4, str2, tL_secureRequiredType4, str3, z2, i);
                runnable.run();
            }
        });
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        h58 h58Var;
        int i;
        int i2;
        b68 b68Var = this.p.d;
        if (tL_error != null) {
            boolean equals = tL_error.text.equals("EMAIL_VERIFICATION_NEEDED");
            String str = this.b;
            if (equals) {
                TL_account.sendVerifyEmailCode sendverifyemailcode = new TL_account.sendVerifyEmailCode();
                sendverifyemailcode.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                sendverifyemailcode.email = str;
                i2 = ((e) b68Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(sendverifyemailcode, new go0(this, this.b, this.e, this.n, this.a, (byte) 13));
                return;
            }
            h58Var = this;
            if (tL_error.text.equals("PHONE_VERIFICATION_NEEDED")) {
                pl.e3(new vh7(h58Var.a, tL_error, str, (byte) 23));
                return;
            }
        } else {
            h58Var = this;
            TLRPC.TL_inputSecureValue tL_inputSecureValue = h58Var.o;
            if (tL_inputSecureValue != null) {
                TL_account.saveSecureValue savesecurevalue = new TL_account.saveSecureValue();
                savesecurevalue.value = tL_inputSecureValue;
                savesecurevalue.secure_secret_id = b68Var.c1;
                i = ((e) b68Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(savesecurevalue, new rp7(h58Var, (TLRPC.TL_secureValue) tLObject, (byte) 2));
                return;
            }
        }
        h58Var.a(tL_error, (TLRPC.TL_secureValue) tLObject, null);
    }
}
