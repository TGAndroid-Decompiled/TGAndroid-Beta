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
public final class bg8 implements RequestDelegate {
    public final boolean a;
    public final byte[] b;
    public final TL_account.getPasswordSettings c;
    public final String d;
    public final lg8 e;

    public bg8(lg8 lg8Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = lg8Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        int i;
        aw5 aw5Var;
        aw5 aw5Var2;
        int i2;
        lg8 lg8Var = this.e;
        if (lg8Var.c0 == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) lg8Var).currentAccount;
            ztc h = ztc.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.i1;
            h.p0 = SystemClock.elapsedRealtime();
            h.n0 = bArr;
            h.o0 = bArr2;
        }
        int i3 = 0;
        cm.w1(this.e.c0[0]);
        lg8 lg8Var2 = this.e;
        lg8Var2.j1 = true;
        long j = lg8Var2.c;
        if (j == 0) {
            i3 = 8;
        }
        lg8 lg8Var3 = new lg8(i3, j, lg8Var2.h, lg8Var2.r, lg8Var2.d, lg8Var2.e, lg8Var2.n, lg8Var2.H, lg8Var2.N);
        lg8 lg8Var4 = this.e;
        lg8Var3.h1 = lg8Var4.h1;
        i = ((e) lg8Var4).currentAccount;
        ((e) lg8Var3).currentAccount = i;
        lg8 lg8Var5 = this.e;
        lg8Var3.i1 = lg8Var5.i1;
        lg8Var3.g1 = lg8Var5.g1;
        lg8Var3.f1 = lg8Var5.f1;
        lg8Var3.G1 = lg8Var5.G1;
        aw5Var = ((e) lg8Var5).parentLayout;
        if (aw5Var != null) {
            aw5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) aw5Var2).h()) {
                this.e.l1 = lg8Var3;
                return;
            }
        }
        this.e.presentFragment(lg8Var3, true);
    }

    public final void b() {
        int i;
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        lg8 lg8Var = this.e;
        TL_account.Password password = lg8Var.N;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = q8a.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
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
        i = ((e) lg8Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new xf8(this, (byte) 2));
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        if (tL_error != null) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                TL_account.getPassword getpassword = new TL_account.getPassword();
                i = ((e) this.e).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(getpassword, new wa1((byte) 7, this, this.a), 8);
                return;
            }
            cm.f3(new w37(this, this.a, tL_error, (byte) 10));
            return;
        }
        Utilities.e.b(new ho7((Object) this, tLObject, (Object) this.d, this.a, (byte) 9));
    }
}
