package defpackage;

import java.security.SecureRandom;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.p;
public final class oe7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public oe7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oe7.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oe7.b():void");
    }

    private final void c() {
        p28 p28Var = (p28) this.b;
        byte[] bArr = (byte[]) this.c;
        String str = (String) this.d;
        SecureRandom secureRandom = Utilities.b;
        z28 z28Var = p28Var.e;
        secureRandom.setSeed(z28Var.K.secure_random);
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        TL_account.Password password = z28Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = nu9.d(bArr, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        byte[] i1 = z28.i1();
        z28Var.d1 = i1;
        z28Var.c1 = Utilities.g(Utilities.o(32L, i1));
        TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = z28Var.K.new_secure_algo;
        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
            byte[] m = Utilities.m(gl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
            z28Var.f1 = m;
            byte[] bArr2 = new byte[32];
            System.arraycopy(m, 0, bArr2, 0, 32);
            byte[] bArr3 = new byte[16];
            System.arraycopy(z28Var.f1, 32, bArr3, 0, 16);
            byte[] bArr4 = z28Var.d1;
            Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
            updatepasswordsettings.new_settings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
            TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
            TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordinputsettings.new_secure_settings;
            tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
            tL_secureSecretSettings.secure_secret = z28Var.d1;
            tL_secureSecretSettings.secure_secret_id = z28Var.c1;
            passwordinputsettings.flags |= 4;
        }
        ConnectionsManager.getInstance(z28.y0(z28Var)).sendRequest(updatepasswordsettings, new m28(p28Var, (byte) 0));
    }

    private final void d() {
        int i;
        int i2;
        v28 v28Var = (v28) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TL_account.verifyPhone verifyphone = (TL_account.verifyPhone) this.d;
        int i3 = v28Var.M;
        z28 z28Var = v28Var.R;
        z28Var.z1();
        v28Var.K = false;
        if (tL_error == null) {
            v28Var.r();
            v28Var.q();
            z28Var.C1.c(z28Var.F, (String) z28Var.t1.get("phone"), null, null, null, null, null, null, null, null, new q18(z28Var, (byte) 6), null);
            return;
        }
        v28Var.L = tL_error.text;
        if ((i3 == 3 && ((i2 = v28Var.N) == 4 || i2 == 2)) || ((i3 == 2 && ((i = v28Var.N) == 4 || i == 3)) || (i3 == 4 && v28Var.N == 2))) {
            v28Var.p();
        }
        if (i3 == 2) {
            gl.z3(true);
            ep7.e().a(v28Var, ep7.j4);
        } else if (i3 == 3) {
            gl.y3(true);
            ep7.e().a(v28Var, ep7.k4);
        }
        v28Var.J = true;
        if (i3 != 3) {
            ij.c0(z28.k0(z28Var), tL_error, z28Var, verifyphone, new Object[0]);
        }
        z28Var.P1(true, false);
        if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                v28Var.c(true);
                z28Var.M1(null, 0, true);
                return;
            }
            return;
        }
        int i4 = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = v28Var.d;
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
        ((an7) this.d).run();
        pVar.I0(false);
        pVar.M0(true, false);
    }

    private final void f() {
        ((p) this.b).k0((TL_account.Password) this.c, (byte[]) this.d);
    }

    private final void g() {
        ((p) this.b).s0((TLRPC.TL_error) this.c, (TLRPC.TL_payments_sendPaymentForm) this.d);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oe7.run():void");
    }

    public oe7(Object obj, Object obj2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = arrayList;
    }
}
