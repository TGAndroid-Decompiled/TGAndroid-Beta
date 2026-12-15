package defpackage;

import android.app.Dialog;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class cj7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public cj7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj7.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj7.b():void");
    }

    private final void c() {
        m41 m41Var;
        e41 Q;
        i1b i1bVar = (i1b) this.c;
        TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
        String str = (String) this.b;
        e S = LaunchActivity.S();
        if (i1bVar != null) {
            m41Var = (m41) i1bVar.run();
        } else {
            m41Var = null;
        }
        if (m41Var == null) {
            if (S != null) {
                m41Var = m41.b0(S);
            } else {
                m41Var = m41.Y();
            }
        }
        TLRPC.Document document = starGift.getDocument();
        if (document != null) {
            Q = m41Var.q(document, str);
        } else {
            Q = m41Var.Q(2131623990, 36, str);
        }
        Q.u = true;
        Q.j();
    }

    private final void d() {
        ((e28) this.c).i0((TLObject) this.d, (TLRPC.TL_error) this.b);
    }

    private final void e() {
        String G;
        o98 o98Var = (o98) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
        TLObject tLObject = (TLObject) this.d;
        o98Var.B1();
        if (tL_error == null) {
            TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(o98Var.getParentActivity());
            String a0 = fi6.a0("RestoreEmailSent", null, 2131745719, tL_auth_passwordRecovery.email_pattern);
            de deVar = alertDialog$Builder.a;
            deVar.U = a0;
            deVar.S = fi6.M0(2131745717, null);
            alertDialog$Builder.j(fi6.M0(2131747473, null), new et6(o98Var, tL_auth_passwordRecovery, (byte) 17));
            Dialog showDialog = o98Var.showDialog(deVar);
            if (showDialog != null) {
                showDialog.setCanceledOnTouchOutside(false);
                showDialog.setCancelable(false);
            }
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = fi6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = fi6.G(intValue / 60, "Minutes", new Object[0]);
            }
            o98Var.Q1(fi6.M0(2131689472, null), fi6.a0("FloodWaitTime", null, 2131750640, G));
        } else {
            o98Var.Q1(fi6.M0(2131689472, null), tL_error.text);
        }
    }

    private final void f() {
        ((vt4) this.c).S(((TLRPC.TL_error) this.d).text, (String) this.b);
    }

    private final void g() {
        e98 e98Var = (e98) this.c;
        byte[] bArr = (byte[]) this.d;
        String str = (String) this.b;
        SecureRandom secureRandom = Utilities.b;
        o98 o98Var = e98Var.e;
        secureRandom.setSeed(o98Var.K.secure_random);
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        TL_account.Password password = o98Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = y0a.d(bArr, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        byte[] k1 = o98.k1();
        o98Var.d1 = k1;
        o98Var.c1 = Utilities.g(Utilities.o(32L, k1));
        TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = o98Var.K.new_secure_algo;
        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
            byte[] m = Utilities.m(bm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
            o98Var.f1 = m;
            byte[] bArr2 = new byte[32];
            System.arraycopy(m, 0, bArr2, 0, 32);
            byte[] bArr3 = new byte[16];
            System.arraycopy(o98Var.f1, 32, bArr3, 0, 16);
            byte[] bArr4 = o98Var.d1;
            Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
            updatepasswordsettings.new_settings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
            TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
            TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordinputsettings.new_secure_settings;
            tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
            tL_secureSecretSettings.secure_secret = o98Var.d1;
            tL_secureSecretSettings.secure_secret_id = o98Var.c1;
            passwordinputsettings.flags |= 4;
        }
        ConnectionsManager.getInstance(o98.A0(o98Var)).sendRequest(updatepasswordsettings, new b98(e98Var, (byte) 0));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj7.run():void");
    }

    public cj7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
