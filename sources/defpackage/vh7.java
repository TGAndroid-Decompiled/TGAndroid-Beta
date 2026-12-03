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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.p;
public final class vh7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public vh7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh7.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh7.b():void");
    }

    private final void c() {
        ((NotificationsSettingsActivity) this.b).E0((ArrayList) this.c, (yw2) this.d);
    }

    private final void d() {
        boolean[] zArr = (boolean[]) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        nv7 nv7Var = (nv7) this.d;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            runnable.run();
        }
        nv7Var.a(0L);
    }

    private final void e() {
        boolean[] zArr = (boolean[]) this.b;
        k11 k11Var = (k11) this.c;
        qd qdVar = (qd) this.d;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        k11Var.c(false);
        qdVar.dismiss();
    }

    private final void f() {
        ((ty7) this.b).h0((TLObject) this.d, (TLRPC.TL_error) this.c);
    }

    private final void g() {
        String G;
        b68 b68Var = (b68) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        b68Var.A1();
        if (tL_error == null) {
            TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b68Var.getParentActivity());
            String a0 = qf6.a0("RestoreEmailSent", null, 2131745791, tL_auth_passwordRecovery.email_pattern);
            qd qdVar = alertDialog$Builder.a;
            qdVar.U = a0;
            qdVar.S = qf6.M0(2131745789, null);
            alertDialog$Builder.j(qf6.M0(2131747545, null), new rq6(b68Var, tL_auth_passwordRecovery, (byte) 15));
            Dialog showDialog = b68Var.showDialog(qdVar);
            if (showDialog != null) {
                showDialog.setCanceledOnTouchOutside(false);
                showDialog.setCancelable(false);
            }
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = qf6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = qf6.G(intValue / 60, "Minutes", new Object[0]);
            }
            b68Var.P1(qf6.M0(2131689472, null), qf6.a0("FloodWaitTime", null, 2131750638, G));
        } else {
            b68Var.P1(qf6.M0(2131689472, null), tL_error.text);
        }
    }

    private final void h() {
        ((up4) this.b).b0(((TLRPC.TL_error) this.c).text, (String) this.d);
    }

    private final void i() {
        int i;
        q58 q58Var = (q58) this.b;
        byte[] bArr = (byte[]) this.c;
        String str = (String) this.d;
        SecureRandom secureRandom = Utilities.b;
        b68 b68Var = q58Var.e;
        secureRandom.setSeed(b68Var.K.secure_random);
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        TL_account.Password password = b68Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = ox9.d(bArr, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        byte[] j1 = b68.j1();
        b68Var.d1 = j1;
        b68Var.c1 = Utilities.g(Utilities.o(32L, j1));
        TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = b68Var.K.new_secure_algo;
        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
            byte[] m = Utilities.m(pl.i1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
            b68Var.f1 = m;
            byte[] bArr2 = new byte[32];
            System.arraycopy(m, 0, bArr2, 0, 32);
            byte[] bArr3 = new byte[16];
            System.arraycopy(b68Var.f1, 32, bArr3, 0, 16);
            byte[] bArr4 = b68Var.d1;
            Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
            updatepasswordsettings.new_settings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
            TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
            TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordinputsettings.new_secure_settings;
            tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
            tL_secureSecretSettings.secure_secret = b68Var.d1;
            tL_secureSecretSettings.secure_secret_id = b68Var.c1;
            passwordinputsettings.flags |= 4;
        }
        i = ((e) b68Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(updatepasswordsettings, new n58(q58Var, (byte) 0));
    }

    private final void j() {
        int i;
        int i2;
        int i3;
        x58 x58Var = (x58) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TL_account.verifyPhone verifyphone = (TL_account.verifyPhone) this.d;
        int i4 = x58Var.M;
        b68 b68Var = x58Var.R;
        b68Var.A1();
        x58Var.K = false;
        if (tL_error == null) {
            x58Var.r();
            x58Var.q();
            b68Var.C1.c(b68Var.F, (String) b68Var.t1.get("phone"), null, null, null, null, null, null, null, null, new r48(b68Var, (byte) 6), null);
            return;
        }
        x58Var.L = tL_error.text;
        if ((i4 == 3 && ((i3 = x58Var.N) == 4 || i3 == 2)) || ((i4 == 2 && ((i = x58Var.N) == 4 || i == 3)) || (i4 == 4 && x58Var.N == 2))) {
            x58Var.p();
        }
        if (i4 == 2) {
            pl.A3(true);
            es7.e().a(x58Var, es7.j4);
        } else if (i4 == 3) {
            pl.z3(true);
            es7.e().a(x58Var, es7.k4);
        }
        x58Var.J = true;
        if (i4 != 3) {
            i2 = ((e) b68Var).currentAccount;
            rj.c0(i2, tL_error, b68Var, verifyphone, new Object[0]);
        }
        b68Var.Q1(true, false);
        if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                x58Var.c(true);
                b68Var.N1(null, 0, true);
                return;
            }
            return;
        }
        int i5 = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = x58Var.d;
            if (i5 < editTextBoldCursorArr.length) {
                editTextBoldCursorArr[i5].setText("");
                i5++;
            } else {
                editTextBoldCursorArr[0].requestFocus();
                return;
            }
        }
    }

    private final void k() {
        p pVar = (p) this.b;
        pVar.getClass();
        pVar.F0 = (TLRPC.TL_payments_validatedRequestedInfo) this.c;
        ((sp7) this.d).run();
        pVar.J0(false);
        pVar.N0(true, false);
    }

    private final void l() {
        ((p) this.b).m0((TL_account.Password) this.c, (byte[]) this.d);
    }

    private final void m() {
        ((p) this.b).u0((TLRPC.TL_error) this.c, (TLRPC.TL_payments_sendPaymentForm) this.d);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh7.run():void");
    }
}
