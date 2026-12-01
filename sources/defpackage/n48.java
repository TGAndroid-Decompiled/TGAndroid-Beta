package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class n48 implements RequestDelegate {
    public final zo4 a;
    public final String b;
    public final TL_account.saveSecureValue c;
    public final TLRPC.TL_secureRequiredType d;
    public final TLRPC.TL_secureRequiredType e;
    public final ArrayList f;
    public final f3a g;
    public final f3a h;
    public final f3a i;
    public final ArrayList j;
    public final String k;
    public final String l;
    public final Runnable m;
    public final o48 n;
    public final TLRPC.TL_inputSecureValue o;
    public final o48 p;

    public n48(o48 o48Var, zo4 zo4Var, String str, TL_account.saveSecureValue savesecurevalue, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, ArrayList arrayList, f3a f3aVar, f3a f3aVar2, f3a f3aVar3, ArrayList arrayList2, String str2, String str3, Runnable runnable, o48 o48Var2, TLRPC.TL_inputSecureValue tL_inputSecureValue) {
        this.p = o48Var;
        this.a = zo4Var;
        this.b = str;
        this.c = savesecurevalue;
        this.d = tL_secureRequiredType;
        this.e = tL_secureRequiredType2;
        this.f = arrayList;
        this.g = f3aVar;
        this.h = f3aVar2;
        this.i = f3aVar3;
        this.j = arrayList2;
        this.k = str2;
        this.l = str3;
        this.m = runnable;
        this.n = o48Var2;
        this.o = tL_inputSecureValue;
    }

    public final void a(final TLRPC.TL_error tL_error, final TLRPC.TL_secureValue tL_secureValue, final TLRPC.TL_secureValue tL_secureValue2) {
        o48 o48Var = this.p;
        final boolean z = o48Var.b;
        final int i = o48Var.c;
        final zo4 zo4Var = this.a;
        final String str = this.b;
        final TL_account.saveSecureValue savesecurevalue = this.c;
        final TLRPC.TL_secureRequiredType tL_secureRequiredType = this.d;
        final TLRPC.TL_secureRequiredType tL_secureRequiredType2 = this.e;
        final ArrayList arrayList = this.f;
        final f3a f3aVar = this.g;
        final f3a f3aVar2 = this.h;
        final f3a f3aVar3 = this.i;
        final ArrayList arrayList2 = this.j;
        final String str2 = this.k;
        final String str3 = this.l;
        final Runnable runnable = this.m;
        gl.d3(new Runnable() {
            @Override
            public final void run() {
                TLRPC.TL_secureRequiredType tL_secureRequiredType3;
                int i2;
                h58 h58Var = n48.this.p.d;
                TLRPC.TL_error tL_error2 = tL_error;
                String str4 = str;
                if (tL_error2 != null) {
                    zo4 zo4Var2 = zo4Var;
                    if (zo4Var2 != null) {
                        zo4Var2.b0(tL_error2.text, str4);
                    }
                    i2 = ((e) h58Var).currentAccount;
                    ij.c0(i2, tL_error2, h58Var, savesecurevalue, str4);
                    return;
                }
                boolean z2 = z;
                TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                TLRPC.TL_secureRequiredType tL_secureRequiredType5 = tL_secureRequiredType2;
                if (z2) {
                    if (tL_secureRequiredType4 != null) {
                        h58Var.J1(tL_secureRequiredType4);
                    } else {
                        h58Var.J1(tL_secureRequiredType5);
                    }
                } else {
                    h58Var.J1(tL_secureRequiredType5);
                    h58Var.J1(tL_secureRequiredType4);
                }
                TLRPC.TL_secureValue tL_secureValue3 = tL_secureValue;
                if (tL_secureValue3 != null) {
                    h58Var.E.values.add(tL_secureValue3);
                }
                TLRPC.TL_secureValue tL_secureValue4 = tL_secureValue2;
                if (tL_secureValue4 != null) {
                    h58Var.E.values.add(tL_secureValue4);
                }
                ArrayList arrayList3 = arrayList;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        f3a f3aVar4 = (f3a) arrayList3.get(i3);
                        if (f3aVar4.d != null) {
                            int size2 = tL_secureValue3.files.size();
                            int i4 = 0;
                            while (i4 < size2) {
                                TLRPC.SecureFile secureFile = tL_secureValue3.files.get(i4);
                                if (secureFile instanceof TLRPC.TL_secureFile) {
                                    TLRPC.TL_secureFile tL_secureFile = (TLRPC.TL_secureFile) secureFile;
                                    tL_secureRequiredType3 = tL_secureRequiredType5;
                                    if (Utilities.d(f3aVar4.e, tL_secureFile.secret, 0)) {
                                        o48.b(f3aVar4, tL_secureFile);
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
                f3a f3aVar5 = f3aVar;
                if (f3aVar5 != null && f3aVar5.d != null) {
                    TLRPC.SecureFile secureFile2 = tL_secureValue3.selfie;
                    if (secureFile2 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile2 = (TLRPC.TL_secureFile) secureFile2;
                        if (Utilities.d(f3aVar5.e, tL_secureFile2.secret, 0)) {
                            o48.b(f3aVar5, tL_secureFile2);
                        }
                    }
                }
                f3a f3aVar6 = f3aVar2;
                if (f3aVar6 != null && f3aVar6.d != null) {
                    TLRPC.SecureFile secureFile3 = tL_secureValue3.front_side;
                    if (secureFile3 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile3 = (TLRPC.TL_secureFile) secureFile3;
                        if (Utilities.d(f3aVar6.e, tL_secureFile3.secret, 0)) {
                            o48.b(f3aVar6, tL_secureFile3);
                        }
                    }
                }
                f3a f3aVar7 = f3aVar3;
                if (f3aVar7 != null && f3aVar7.d != null) {
                    TLRPC.SecureFile secureFile4 = tL_secureValue3.reverse_side;
                    if (secureFile4 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile4 = (TLRPC.TL_secureFile) secureFile4;
                        if (Utilities.d(f3aVar7.e, tL_secureFile4.secret, 0)) {
                            o48.b(f3aVar7, tL_secureFile4);
                        }
                    }
                }
                ArrayList arrayList4 = arrayList2;
                if (arrayList4 != null && !arrayList4.isEmpty()) {
                    int size3 = arrayList4.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        f3a f3aVar8 = (f3a) arrayList4.get(i5);
                        if (f3aVar8.d != null) {
                            int size4 = tL_secureValue3.translation.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size4) {
                                    TLRPC.SecureFile secureFile5 = tL_secureValue3.translation.get(i6);
                                    if (secureFile5 instanceof TLRPC.TL_secureFile) {
                                        TLRPC.TL_secureFile tL_secureFile5 = (TLRPC.TL_secureFile) secureFile5;
                                        if (Utilities.d(f3aVar8.e, tL_secureFile5.secret, 0)) {
                                            o48.b(f3aVar8, tL_secureFile5);
                                            break;
                                        }
                                    }
                                    i6++;
                                }
                            }
                        }
                    }
                }
                h58Var.N1(tL_secureRequiredType6, str4, str2, tL_secureRequiredType4, str3, z2, i);
                runnable.run();
            }
        });
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        n48 n48Var;
        int i;
        int i2;
        h58 h58Var = this.p.d;
        if (tL_error != null) {
            boolean equals = tL_error.text.equals("EMAIL_VERIFICATION_NEEDED");
            String str = this.b;
            if (equals) {
                TL_account.sendVerifyEmailCode sendverifyemailcode = new TL_account.sendVerifyEmailCode();
                sendverifyemailcode.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                sendverifyemailcode.email = str;
                i2 = ((e) h58Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(sendverifyemailcode, new tn0(this, this.b, this.e, this.n, this.a, (byte) 13));
                return;
            }
            n48Var = this;
            if (tL_error.text.equals("PHONE_VERIFICATION_NEEDED")) {
                gl.d3(new yg7(n48Var.a, tL_error, str, (byte) 22));
                return;
            }
        } else {
            n48Var = this;
            TLRPC.TL_inputSecureValue tL_inputSecureValue = n48Var.o;
            if (tL_inputSecureValue != null) {
                TL_account.saveSecureValue savesecurevalue = new TL_account.saveSecureValue();
                savesecurevalue.value = tL_inputSecureValue;
                savesecurevalue.secure_secret_id = h58Var.c1;
                i = ((e) h58Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(savesecurevalue, new ap7(n48Var, (TLRPC.TL_secureValue) tLObject, (byte) 2));
                return;
            }
        }
        n48Var.a(tL_error, (TLRPC.TL_secureValue) tLObject, null);
    }
}
