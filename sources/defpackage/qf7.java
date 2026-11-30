package defpackage;

import java.security.SecureRandom;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.p;
public final class qf7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public qf7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qf7.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qf7.b():void");
    }

    private final void c() {
        w38 w38Var = (w38) this.b;
        byte[] bArr = (byte[]) this.c;
        String str = (String) this.d;
        SecureRandom secureRandom = Utilities.b;
        g48 g48Var = w38Var.e;
        secureRandom.setSeed(g48Var.K.secure_random);
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        TL_account.Password password = g48Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = vv9.d(bArr, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        byte[] i1 = g48.i1();
        g48Var.d1 = i1;
        g48Var.c1 = Utilities.g(Utilities.o(32L, i1));
        TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = g48Var.K.new_secure_algo;
        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
            byte[] m = Utilities.m(hl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
            g48Var.f1 = m;
            byte[] bArr2 = new byte[32];
            System.arraycopy(m, 0, bArr2, 0, 32);
            byte[] bArr3 = new byte[16];
            System.arraycopy(g48Var.f1, 32, bArr3, 0, 16);
            byte[] bArr4 = g48Var.d1;
            Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
            updatepasswordsettings.new_settings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
            TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
            TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordinputsettings.new_secure_settings;
            tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
            tL_secureSecretSettings.secure_secret = g48Var.d1;
            tL_secureSecretSettings.secure_secret_id = g48Var.c1;
            passwordinputsettings.flags |= 4;
        }
        ConnectionsManager.getInstance(g48.y0(g48Var)).sendRequest(updatepasswordsettings, new t38(w38Var, (byte) 0));
    }

    private final void d() {
        int i;
        int i2;
        c48 c48Var = (c48) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TL_account.verifyPhone verifyphone = (TL_account.verifyPhone) this.d;
        int i3 = c48Var.M;
        g48 g48Var = c48Var.R;
        g48Var.z1();
        c48Var.K = false;
        if (tL_error == null) {
            c48Var.r();
            c48Var.q();
            g48Var.C1.c(g48Var.F, (String) g48Var.t1.get("phone"), null, null, null, null, null, null, null, null, new x28(g48Var, (byte) 6), null);
            return;
        }
        c48Var.L = tL_error.text;
        if ((i3 == 3 && ((i2 = c48Var.N) == 4 || i2 == 2)) || ((i3 == 2 && ((i = c48Var.N) == 4 || i == 3)) || (i3 == 4 && c48Var.N == 2))) {
            c48Var.p();
        }
        if (i3 == 2) {
            hl.z3(true);
            lq7.e().a(c48Var, lq7.j4);
        } else if (i3 == 3) {
            hl.y3(true);
            lq7.e().a(c48Var, lq7.k4);
        }
        c48Var.J = true;
        if (i3 != 3) {
            jj.c0(g48.l0(g48Var), tL_error, g48Var, verifyphone, new Object[0]);
        }
        g48Var.P1(true, false);
        if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                c48Var.c(true);
                g48Var.M1(null, 0, true);
                return;
            }
            return;
        }
        int i4 = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = c48Var.d;
            if (i4 < editTextBoldCursorArr.length) {
                editTextBoldCursorArr[i4].setText("");
                i4++;
            } else {
                editTextBoldCursorArr[0].requestFocus();
                return;
            }
        }
    }

    private final void e() {
        p pVar = (p) this.b;
        pVar.getClass();
        pVar.F0 = (TLRPC.TL_payments_validatedRequestedInfo) this.c;
        ((co7) this.d).run();
        pVar.I0(false);
        pVar.M0(true, false);
    }

    private final void f() {
        ((p) this.b).l0((TL_account.Password) this.c, (byte[]) this.d);
    }

    private final void g() {
        ((p) this.b).t0((TLRPC.TL_error) this.c, (TLRPC.TL_payments_sendPaymentForm) this.d);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qf7.run():void");
    }

    public qf7(Object obj, Object obj2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = arrayList;
    }
}
