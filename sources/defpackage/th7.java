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
public final class th7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public th7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.th7.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.th7.b():void");
    }

    private final void c() {
        ((NotificationsSettingsActivity) this.b).E0((ArrayList) this.c, (xw2) this.d);
    }

    private final void d() {
        boolean[] zArr = (boolean[]) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        mv7 mv7Var = (mv7) this.d;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            runnable.run();
        }
        mv7Var.a(0L);
    }

    private final void e() {
        boolean[] zArr = (boolean[]) this.b;
        j11 j11Var = (j11) this.c;
        pd pdVar = (pd) this.d;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        j11Var.c(false);
        pdVar.dismiss();
    }

    private final void f() {
        ((sy7) this.b).h0((TLObject) this.d, (TLRPC.TL_error) this.c);
    }

    private final void g() {
        String G;
        a68 a68Var = (a68) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        a68Var.A1();
        if (tL_error == null) {
            TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(a68Var.getParentActivity());
            String a0 = of6.a0("RestoreEmailSent", null, 2131745794, tL_auth_passwordRecovery.email_pattern);
            pd pdVar = alertDialog$Builder.a;
            pdVar.U = a0;
            pdVar.S = of6.M0(2131745792, null);
            alertDialog$Builder.j(of6.M0(2131747545, null), new pq6(a68Var, tL_auth_passwordRecovery, (byte) 15));
            Dialog showDialog = a68Var.showDialog(pdVar);
            if (showDialog != null) {
                showDialog.setCanceledOnTouchOutside(false);
                showDialog.setCancelable(false);
            }
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = of6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = of6.G(intValue / 60, "Minutes", new Object[0]);
            }
            a68Var.P1(of6.M0(2131689472, null), of6.a0("FloodWaitTime", null, 2131750638, G));
        } else {
            a68Var.P1(of6.M0(2131689472, null), tL_error.text);
        }
    }

    private final void h() {
        ((sp4) this.b).b0(((TLRPC.TL_error) this.c).text, (String) this.d);
    }

    private final void i() {
        int i;
        p58 p58Var = (p58) this.b;
        byte[] bArr = (byte[]) this.c;
        String str = (String) this.d;
        SecureRandom secureRandom = Utilities.b;
        a68 a68Var = p58Var.e;
        secureRandom.setSeed(a68Var.K.secure_random);
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        TL_account.Password password = a68Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = nx9.d(bArr, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        byte[] j1 = a68.j1();
        a68Var.d1 = j1;
        a68Var.c1 = Utilities.g(Utilities.o(32L, j1));
        TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = a68Var.K.new_secure_algo;
        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
            byte[] m = Utilities.m(ol.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
            a68Var.f1 = m;
            byte[] bArr2 = new byte[32];
            System.arraycopy(m, 0, bArr2, 0, 32);
            byte[] bArr3 = new byte[16];
            System.arraycopy(a68Var.f1, 32, bArr3, 0, 16);
            byte[] bArr4 = a68Var.d1;
            Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
            updatepasswordsettings.new_settings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
            TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
            TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordinputsettings.new_secure_settings;
            tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
            tL_secureSecretSettings.secure_secret = a68Var.d1;
            tL_secureSecretSettings.secure_secret_id = a68Var.c1;
            passwordinputsettings.flags |= 4;
        }
        i = ((e) a68Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(updatepasswordsettings, new m58(p58Var, (byte) 0));
    }

    private final void j() {
        int i;
        int i2;
        int i3;
        w58 w58Var = (w58) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TL_account.verifyPhone verifyphone = (TL_account.verifyPhone) this.d;
        int i4 = w58Var.M;
        a68 a68Var = w58Var.R;
        a68Var.A1();
        w58Var.K = false;
        if (tL_error == null) {
            w58Var.r();
            w58Var.q();
            a68Var.C1.c(a68Var.F, (String) a68Var.t1.get("phone"), null, null, null, null, null, null, null, null, new q48(a68Var, (byte) 6), null);
            return;
        }
        w58Var.L = tL_error.text;
        if ((i4 == 3 && ((i3 = w58Var.N) == 4 || i3 == 2)) || ((i4 == 2 && ((i = w58Var.N) == 4 || i == 3)) || (i4 == 4 && w58Var.N == 2))) {
            w58Var.p();
        }
        if (i4 == 2) {
            ol.z3(true);
            ds7.e().a(w58Var, ds7.j4);
        } else if (i4 == 3) {
            ol.y3(true);
            ds7.e().a(w58Var, ds7.k4);
        }
        w58Var.J = true;
        if (i4 != 3) {
            i2 = ((e) a68Var).currentAccount;
            qj.c0(i2, tL_error, a68Var, verifyphone, new Object[0]);
        }
        a68Var.Q1(true, false);
        if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                w58Var.c(true);
                a68Var.N1(null, 0, true);
                return;
            }
            return;
        }
        int i5 = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = w58Var.d;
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
        ((rp7) this.d).run();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.th7.run():void");
    }
}
