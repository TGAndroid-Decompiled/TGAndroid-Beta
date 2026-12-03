package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class p58 implements RequestDelegate {
    public final boolean a;
    public final byte[] b;
    public final TL_account.getPasswordSettings c;
    public final String d;
    public final a68 e;

    public p58(a68 a68Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = a68Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        int i;
        qo5 qo5Var;
        qo5 qo5Var2;
        int i2;
        a68 a68Var = this.e;
        if (a68Var.Z == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) a68Var).currentAccount;
            xgc h = xgc.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        int i3 = 0;
        ol.u1(this.e.Z[0]);
        a68 a68Var2 = this.e;
        a68Var2.g1 = true;
        long j = a68Var2.c;
        if (j == 0) {
            i3 = 8;
        }
        a68 a68Var3 = new a68(i3, j, a68Var2.h, a68Var2.r, a68Var2.d, a68Var2.e, a68Var2.n, a68Var2.E, a68Var2.K);
        a68 a68Var4 = this.e;
        a68Var3.e1 = a68Var4.e1;
        i = ((e) a68Var4).currentAccount;
        ((e) a68Var3).currentAccount = i;
        a68 a68Var5 = this.e;
        a68Var3.f1 = a68Var5.f1;
        a68Var3.d1 = a68Var5.d1;
        a68Var3.c1 = a68Var5.c1;
        a68Var3.D1 = a68Var5.D1;
        qo5Var = ((e) a68Var5).parentLayout;
        if (qo5Var != null) {
            qo5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) qo5Var2).h()) {
                this.e.i1 = a68Var3;
                return;
            }
        }
        this.e.presentFragment(a68Var3, true);
    }

    public final void b() {
        int i;
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        a68 a68Var = this.e;
        TL_account.Password password = a68Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = nx9.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
        updatepasswordsettings.new_settings = passwordinputsettings;
        passwordinputsettings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
        TLRPC.TL_secureSecretSettings tL_secureSecretSettings = updatepasswordsettings.new_settings.new_secure_settings;
        tL_secureSecretSettings.secure_secret = new byte[0];
        tL_secureSecretSettings.secure_algo = new TLRPC.TL_securePasswordKdfAlgoUnknown();
        TL_account.passwordInputSettings passwordinputsettings2 = updatepasswordsettings.new_settings;
        passwordinputsettings2.new_secure_settings.secure_secret_id = 0L;
        passwordinputsettings2.flags |= 4;
        i = ((e) a68Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new m58(this, (byte) 2));
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        if (tL_error != null) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                TL_account.getPassword getpassword = new TL_account.getPassword();
                i = ((e) this.e).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(getpassword, new q91((byte) 7, this, this.a), 8);
                return;
            }
            ol.d3(new rv6(this, this.a, tL_error, (byte) 9));
            return;
        }
        Utilities.e.c(new pf7(this, tLObject, this.d, this.a, (byte) 8));
    }
}
