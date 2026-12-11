package defpackage;

import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class fi7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public fi7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi7.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi7.b():void");
    }

    private final void c() {
        c88 c88Var = (c88) this.c;
        byte[] bArr = (byte[]) this.d;
        String str = (String) this.b;
        SecureRandom secureRandom = Utilities.b;
        m88 m88Var = c88Var.e;
        secureRandom.setSeed(m88Var.K.secure_random);
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        TL_account.Password password = m88Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = sz9.d(bArr, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        byte[] k1 = m88.k1();
        m88Var.d1 = k1;
        m88Var.c1 = Utilities.g(Utilities.o(32L, k1));
        TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = m88Var.K.new_secure_algo;
        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
            byte[] m = Utilities.m(am.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
            m88Var.f1 = m;
            byte[] bArr2 = new byte[32];
            System.arraycopy(m, 0, bArr2, 0, 32);
            byte[] bArr3 = new byte[16];
            System.arraycopy(m88Var.f1, 32, bArr3, 0, 16);
            byte[] bArr4 = m88Var.d1;
            Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
            updatepasswordsettings.new_settings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
            TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
            TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordinputsettings.new_secure_settings;
            tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
            tL_secureSecretSettings.secure_secret = m88Var.d1;
            tL_secureSecretSettings.secure_secret_id = m88Var.c1;
            passwordinputsettings.flags |= 4;
        }
        ConnectionsManager.getInstance(m88.A0(m88Var)).sendRequest(updatepasswordsettings, new z78(c88Var, (byte) 0));
    }

    private final void d() {
        int i;
        int i2;
        i88 i88Var = (i88) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TL_account.verifyPhone verifyphone = (TL_account.verifyPhone) this.b;
        int i3 = i88Var.M;
        m88 m88Var = i88Var.R;
        m88Var.B1();
        i88Var.K = false;
        if (tL_error == null) {
            i88Var.r();
            i88Var.q();
            m88Var.C1.c(m88Var.F, (String) m88Var.t1.get("phone"), null, null, null, null, null, null, null, null, new c78(m88Var, (byte) 6), null);
            return;
        }
        i88Var.L = tL_error.text;
        if ((i3 == 3 && ((i2 = i88Var.N) == 4 || i2 == 2)) || ((i3 == 2 && ((i = i88Var.N) == 4 || i == 3)) || (i3 == 4 && i88Var.N == 2))) {
            i88Var.p();
        }
        if (i3 == 2) {
            am.B3(true);
            ru7.e().a(i88Var, ru7.l4);
        } else if (i3 == 3) {
            am.A3(true);
            ru7.e().a(i88Var, ru7.m4);
        }
        i88Var.J = true;
        if (i3 != 3) {
            ck.c0(m88.n0(m88Var), tL_error, m88Var, verifyphone, new Object[0]);
        }
        m88Var.R1(true, false);
        if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                i88Var.c(true);
                m88Var.O1(null, 0, true);
                return;
            }
            return;
        }
        int i4 = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = i88Var.d;
            if (i4 < editTextBoldCursorArr.length) {
                editTextBoldCursorArr[i4].setText("");
                i4++;
            } else {
                editTextBoldCursorArr[0].requestFocus();
                return;
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi7.run():void");
    }

    public fi7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
