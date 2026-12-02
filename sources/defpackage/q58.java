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
public final class q58 implements RequestDelegate {
    public final boolean a;
    public final byte[] b;
    public final TL_account.getPasswordSettings c;
    public final String d;
    public final b68 e;

    public q58(b68 b68Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = b68Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        int i;
        ro5 ro5Var;
        ro5 ro5Var2;
        int i2;
        b68 b68Var = this.e;
        if (b68Var.Z == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) b68Var).currentAccount;
            ygc h = ygc.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        int i3 = 0;
        ol.u1(this.e.Z[0]);
        b68 b68Var2 = this.e;
        b68Var2.g1 = true;
        long j = b68Var2.c;
        if (j == 0) {
            i3 = 8;
        }
        b68 b68Var3 = new b68(i3, j, b68Var2.h, b68Var2.r, b68Var2.d, b68Var2.e, b68Var2.n, b68Var2.E, b68Var2.K);
        b68 b68Var4 = this.e;
        b68Var3.e1 = b68Var4.e1;
        i = ((e) b68Var4).currentAccount;
        ((e) b68Var3).currentAccount = i;
        b68 b68Var5 = this.e;
        b68Var3.f1 = b68Var5.f1;
        b68Var3.d1 = b68Var5.d1;
        b68Var3.c1 = b68Var5.c1;
        b68Var3.D1 = b68Var5.D1;
        ro5Var = ((e) b68Var5).parentLayout;
        if (ro5Var != null) {
            ro5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) ro5Var2).h()) {
                this.e.i1 = b68Var3;
                return;
            }
        }
        this.e.presentFragment(b68Var3, true);
    }

    public final void b() {
        int i;
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        b68 b68Var = this.e;
        TL_account.Password password = b68Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = ox9.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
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
        i = ((e) b68Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new n58(this, (byte) 2));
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
            ol.d3(new sv6(this, this.a, tL_error, (byte) 9));
            return;
        }
        Utilities.e.c(new qf7(this, tLObject, this.d, this.a, (byte) 8));
    }
}
