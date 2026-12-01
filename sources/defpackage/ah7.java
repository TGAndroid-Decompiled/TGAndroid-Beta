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
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.p;
public final class ah7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ah7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah7.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah7.b():void");
    }

    private final void c() {
        ((NotificationsSettingsActivity) this.b).E0((ArrayList) this.c, (ew2) this.d);
    }

    private final void d() {
        boolean[] zArr = (boolean[]) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        xu7 xu7Var = (xu7) this.d;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            runnable.run();
        }
        xu7Var.a(0L);
    }

    private final void e() {
        boolean[] zArr = (boolean[]) this.b;
        x01 x01Var = (x01) this.c;
        hd hdVar = (hd) this.d;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        x01Var.c(false);
        hdVar.dismiss();
    }

    private final void f() {
        ((dy7) this.b).h0((TLObject) this.d, (TLRPC.TL_error) this.c);
    }

    private final void g() {
        String G;
        l58 l58Var = (l58) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        l58Var.A1();
        if (tL_error == null) {
            TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(l58Var.getParentActivity());
            String a0 = ue6.a0("RestoreEmailSent", null, 2131745797, tL_auth_passwordRecovery.email_pattern);
            hd hdVar = alertDialog$Builder.a;
            hdVar.U = a0;
            hdVar.S = ue6.M0(2131745795, null);
            alertDialog$Builder.j(ue6.M0(2131747548, null), new wp6(l58Var, tL_auth_passwordRecovery, (byte) 15));
            Dialog showDialog = l58Var.showDialog(hdVar);
            if (showDialog != null) {
                showDialog.setCanceledOnTouchOutside(false);
                showDialog.setCancelable(false);
            }
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = ue6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = ue6.G(intValue / 60, "Minutes", new Object[0]);
            }
            l58Var.P1(ue6.M0(2131689472, null), ue6.a0("FloodWaitTime", null, 2131750638, G));
        } else {
            l58Var.P1(ue6.M0(2131689472, null), tL_error.text);
        }
    }

    private final void h() {
        ((zo4) this.b).b0(((TLRPC.TL_error) this.c).text, (String) this.d);
    }

    private final void i() {
        a58 a58Var = (a58) this.b;
        byte[] bArr = (byte[]) this.c;
        String str = (String) this.d;
        SecureRandom secureRandom = Utilities.b;
        l58 l58Var = a58Var.e;
        secureRandom.setSeed(l58Var.K.secure_random);
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        TL_account.Password password = l58Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = yw9.d(bArr, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        byte[] j1 = l58.j1();
        l58Var.d1 = j1;
        l58Var.c1 = Utilities.g(Utilities.o(32L, j1));
        TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = l58Var.K.new_secure_algo;
        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
            byte[] m = Utilities.m(gl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
            l58Var.f1 = m;
            byte[] bArr2 = new byte[32];
            System.arraycopy(m, 0, bArr2, 0, 32);
            byte[] bArr3 = new byte[16];
            System.arraycopy(l58Var.f1, 32, bArr3, 0, 16);
            byte[] bArr4 = l58Var.d1;
            Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
            updatepasswordsettings.new_settings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
            TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
            TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordinputsettings.new_secure_settings;
            tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
            tL_secureSecretSettings.secure_secret = l58Var.d1;
            tL_secureSecretSettings.secure_secret_id = l58Var.c1;
            passwordinputsettings.flags |= 4;
        }
        ConnectionsManager.getInstance(l58.z0(l58Var)).sendRequest(updatepasswordsettings, new x48(a58Var, (byte) 0));
    }

    private final void j() {
        int i;
        int i2;
        h58 h58Var = (h58) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TL_account.verifyPhone verifyphone = (TL_account.verifyPhone) this.d;
        int i3 = h58Var.M;
        l58 l58Var = h58Var.R;
        l58Var.A1();
        h58Var.K = false;
        if (tL_error == null) {
            h58Var.r();
            h58Var.q();
            l58Var.C1.c(l58Var.F, (String) l58Var.t1.get("phone"), null, null, null, null, null, null, null, null, new b48(l58Var, (byte) 6), null);
            return;
        }
        h58Var.L = tL_error.text;
        if ((i3 == 3 && ((i2 = h58Var.N) == 4 || i2 == 2)) || ((i3 == 2 && ((i = h58Var.N) == 4 || i == 3)) || (i3 == 4 && h58Var.N == 2))) {
            h58Var.p();
        }
        if (i3 == 2) {
            gl.z3(true);
            or7.e().a(h58Var, or7.j4);
        } else if (i3 == 3) {
            gl.y3(true);
            or7.e().a(h58Var, or7.k4);
        }
        h58Var.J = true;
        if (i3 != 3) {
            ij.c0(l58.m0(l58Var), tL_error, l58Var, verifyphone, new Object[0]);
        }
        l58Var.Q1(true, false);
        if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                h58Var.c(true);
                l58Var.N1(null, 0, true);
                return;
            }
            return;
        }
        int i4 = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = h58Var.d;
            if (i4 < editTextBoldCursorArr.length) {
                editTextBoldCursorArr[i4].setText("");
                i4++;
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
        ((cp7) this.d).run();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah7.run():void");
    }
}
