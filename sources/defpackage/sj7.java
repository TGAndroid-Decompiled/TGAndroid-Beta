package defpackage;

import android.app.Dialog;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class sj7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public sj7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sj7.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sj7.b():void");
    }

    private final void c() {
        String G;
        w88 w88Var = (w88) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        w88Var.A1();
        if (tL_error == null) {
            TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(w88Var.getParentActivity());
            String a0 = kh6.a0("RestoreEmailSent", null, 2131745743, tL_auth_passwordRecovery.email_pattern);
            de deVar = alertDialog$Builder.a;
            deVar.U = a0;
            deVar.S = kh6.M0(2131745741, null);
            alertDialog$Builder.j(kh6.M0(2131747497, null), new ns6(w88Var, tL_auth_passwordRecovery, (byte) 15));
            Dialog showDialog = w88Var.showDialog(deVar);
            if (showDialog != null) {
                showDialog.setCanceledOnTouchOutside(false);
                showDialog.setCancelable(false);
            }
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = kh6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = kh6.G(intValue / 60, "Minutes", new Object[0]);
            }
            w88Var.P1(kh6.M0(2131689472, null), kh6.a0("FloodWaitTime", null, 2131750639, G));
        } else {
            w88Var.P1(kh6.M0(2131689472, null), tL_error.text);
        }
    }

    private final void d() {
        int i;
        m88 m88Var = (m88) this.b;
        byte[] bArr = (byte[]) this.c;
        String str = (String) this.d;
        SecureRandom secureRandom = Utilities.b;
        w88 w88Var = m88Var.e;
        secureRandom.setSeed(w88Var.K.secure_random);
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        TL_account.Password password = w88Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = b0a.d(bArr, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        byte[] j1 = w88.j1();
        w88Var.d1 = j1;
        w88Var.c1 = Utilities.g(Utilities.o(32L, j1));
        TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = w88Var.K.new_secure_algo;
        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
            byte[] m = Utilities.m(bm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
            w88Var.f1 = m;
            byte[] bArr2 = new byte[32];
            System.arraycopy(m, 0, bArr2, 0, 32);
            byte[] bArr3 = new byte[16];
            System.arraycopy(w88Var.f1, 32, bArr3, 0, 16);
            byte[] bArr4 = w88Var.d1;
            Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
            updatepasswordsettings.new_settings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
            TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
            TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordinputsettings.new_secure_settings;
            tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
            tL_secureSecretSettings.secure_secret = w88Var.d1;
            tL_secureSecretSettings.secure_secret_id = w88Var.c1;
            passwordinputsettings.flags |= 4;
        }
        i = ((e) w88Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(updatepasswordsettings, new j88(m88Var, (byte) 0));
    }

    private final void e() {
        int i;
        int i2;
        int i3;
        s88 s88Var = (s88) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TL_account.verifyPhone verifyphone = (TL_account.verifyPhone) this.d;
        int i4 = s88Var.M;
        w88 w88Var = s88Var.R;
        w88Var.A1();
        s88Var.K = false;
        if (tL_error == null) {
            s88Var.r();
            s88Var.q();
            w88Var.C1.c(w88Var.F, (String) w88Var.t1.get("phone"), null, null, null, null, null, null, null, null, new n78(w88Var, (byte) 6), null);
            return;
        }
        s88Var.L = tL_error.text;
        if ((i4 == 3 && ((i3 = s88Var.N) == 4 || i3 == 2)) || ((i4 == 2 && ((i = s88Var.N) == 4 || i == 3)) || (i4 == 4 && s88Var.N == 2))) {
            s88Var.p();
        }
        if (i4 == 2) {
            bm.B3(true);
            dv7.e().a(s88Var, dv7.l4);
        } else if (i4 == 3) {
            bm.A3(true);
            dv7.e().a(s88Var, dv7.m4);
        }
        s88Var.J = true;
        if (i4 != 3) {
            i2 = ((e) w88Var).currentAccount;
            dk.c0(i2, tL_error, w88Var, verifyphone, new Object[0]);
        }
        w88Var.Q1(true, false);
        if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                s88Var.c(true);
                w88Var.N1(null, 0, true);
                return;
            }
            return;
        }
        int i5 = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = s88Var.d;
            if (i5 < editTextBoldCursorArr.length) {
                editTextBoldCursorArr[i5].setText("");
                i5++;
            } else {
                editTextBoldCursorArr[0].requestFocus();
                return;
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sj7.run():void");
    }
}
