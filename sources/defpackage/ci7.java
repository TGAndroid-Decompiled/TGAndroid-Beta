package defpackage;

import android.app.Dialog;
import java.security.SecureRandom;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.p;
public final class ci7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ci7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci7.a():void");
    }

    private final void b() {
        boolean[] zArr = (boolean[]) this.b;
        p11 p11Var = (p11) this.c;
        wd wdVar = (wd) this.d;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        p11Var.c(false);
        wdVar.dismiss();
    }

    private final void c() {
        ((i08) this.b).h0((TLObject) this.d, (TLRPC.TL_error) this.c);
    }

    private final void d() {
        String G;
        r78 r78Var = (r78) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        r78Var.A1();
        if (tL_error == null) {
            TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(r78Var.getParentActivity());
            String a0 = fg6.a0("RestoreEmailSent", null, 2131745752, tL_auth_passwordRecovery.email_pattern);
            wd wdVar = alertDialog$Builder.a;
            wdVar.U = a0;
            wdVar.S = fg6.M0(2131745750, null);
            alertDialog$Builder.j(fg6.M0(2131747506, null), new ir6(r78Var, tL_auth_passwordRecovery, (byte) 15));
            Dialog showDialog = r78Var.showDialog(wdVar);
            if (showDialog != null) {
                showDialog.setCanceledOnTouchOutside(false);
                showDialog.setCancelable(false);
            }
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = fg6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = fg6.G(intValue / 60, "Minutes", new Object[0]);
            }
            r78Var.P1(fg6.M0(2131689472, null), fg6.a0("FloodWaitTime", null, 2131750639, G));
        } else {
            r78Var.P1(fg6.M0(2131689472, null), tL_error.text);
        }
    }

    private final void e() {
        ((et4) this.b).H(((TLRPC.TL_error) this.c).text, (String) this.d);
    }

    private final void f() {
        h78 h78Var = (h78) this.b;
        byte[] bArr = (byte[]) this.c;
        String str = (String) this.d;
        SecureRandom secureRandom = Utilities.b;
        r78 r78Var = h78Var.e;
        secureRandom.setSeed(r78Var.K.secure_random);
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        TL_account.Password password = r78Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = gz9.d(bArr, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        byte[] j1 = r78.j1();
        r78Var.d1 = j1;
        r78Var.c1 = Utilities.g(Utilities.o(32L, j1));
        TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = r78Var.K.new_secure_algo;
        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
            byte[] m = Utilities.m(ul.i1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
            r78Var.f1 = m;
            byte[] bArr2 = new byte[32];
            System.arraycopy(m, 0, bArr2, 0, 32);
            byte[] bArr3 = new byte[16];
            System.arraycopy(r78Var.f1, 32, bArr3, 0, 16);
            byte[] bArr4 = r78Var.d1;
            Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
            updatepasswordsettings.new_settings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
            TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
            TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordinputsettings.new_secure_settings;
            tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
            tL_secureSecretSettings.secure_secret = r78Var.d1;
            tL_secureSecretSettings.secure_secret_id = r78Var.c1;
            passwordinputsettings.flags |= 4;
        }
        ConnectionsManager.getInstance(r78.z0(r78Var)).sendRequest(updatepasswordsettings, new e78(h78Var, (byte) 0));
    }

    private final void g() {
        int i;
        int i2;
        n78 n78Var = (n78) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TL_account.verifyPhone verifyphone = (TL_account.verifyPhone) this.d;
        int i3 = n78Var.M;
        r78 r78Var = n78Var.R;
        r78Var.A1();
        n78Var.K = false;
        if (tL_error == null) {
            n78Var.r();
            n78Var.q();
            r78Var.C1.c(r78Var.F, (String) r78Var.t1.get("phone"), null, null, null, null, null, null, null, null, new i68(r78Var, (byte) 6), null);
            return;
        }
        n78Var.L = tL_error.text;
        if ((i3 == 3 && ((i2 = n78Var.N) == 4 || i2 == 2)) || ((i3 == 2 && ((i = n78Var.N) == 4 || i == 3)) || (i3 == 4 && n78Var.N == 2))) {
            n78Var.p();
        }
        if (i3 == 2) {
            ul.A3(true);
            yt7.e().a(n78Var, yt7.l4);
        } else if (i3 == 3) {
            ul.z3(true);
            yt7.e().a(n78Var, yt7.m4);
        }
        n78Var.J = true;
        if (i3 != 3) {
            xj.c0(r78.m0(r78Var), tL_error, r78Var, verifyphone, new Object[0]);
        }
        r78Var.Q1(true, false);
        if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                n78Var.c(true);
                r78Var.N1(null, 0, true);
                return;
            }
            return;
        }
        int i4 = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = n78Var.d;
            if (i4 < editTextBoldCursorArr.length) {
                editTextBoldCursorArr[i4].setText("");
                i4++;
            } else {
                editTextBoldCursorArr[0].requestFocus();
                return;
            }
        }
    }

    private final void h() {
        p pVar = (p) this.b;
        pVar.getClass();
        pVar.F0 = (TLRPC.TL_payments_validatedRequestedInfo) this.c;
        ((b58) this.d).run();
        pVar.J0(false);
        pVar.N0(true, false);
    }

    private final void i() {
        ((p) this.b).m0((TL_account.Password) this.c, (byte[]) this.d);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci7.run():void");
    }

    public ci7(Object obj, Object obj2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = arrayList;
    }
}
