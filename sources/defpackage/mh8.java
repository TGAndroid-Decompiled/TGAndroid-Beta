package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_account_getPasswordSettings;
import org.telegram.tlgen.TLMethod_account_updatePasswordSettings;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class mh8 implements RequestDelegate {
    public final boolean a;
    public final byte[] b;
    public final TLMethod_account_getPasswordSettings c;
    public final String d;
    public final wh8 e;

    public mh8(wh8 wh8Var, boolean z, byte[] bArr, TLMethod_account_getPasswordSettings tLMethod_account_getPasswordSettings, String str) {
        this.e = wh8Var;
        this.a = z;
        this.b = bArr;
        this.c = tLMethod_account_getPasswordSettings;
        this.d = str;
    }

    public final void a() {
        int i;
        hx5 hx5Var;
        hx5 hx5Var2;
        int i2;
        wh8 wh8Var = this.e;
        if (wh8Var.c0 == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) wh8Var).currentAccount;
            hwc h = hwc.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.i1;
            h.p0 = SystemClock.elapsedRealtime();
            h.n0 = bArr;
            h.o0 = bArr2;
        }
        int i3 = 0;
        cn.x1(this.e.c0[0]);
        wh8 wh8Var2 = this.e;
        wh8Var2.j1 = true;
        long j = wh8Var2.c;
        if (j == 0) {
            i3 = 8;
        }
        wh8 wh8Var3 = new wh8(i3, j, wh8Var2.h, wh8Var2.r, wh8Var2.d, wh8Var2.e, wh8Var2.n, wh8Var2.H, wh8Var2.N);
        wh8 wh8Var4 = this.e;
        wh8Var3.h1 = wh8Var4.h1;
        i = ((e) wh8Var4).currentAccount;
        ((e) wh8Var3).currentAccount = i;
        wh8 wh8Var5 = this.e;
        wh8Var3.i1 = wh8Var5.i1;
        wh8Var3.g1 = wh8Var5.g1;
        wh8Var3.f1 = wh8Var5.f1;
        wh8Var3.G1 = wh8Var5.G1;
        hx5Var = ((e) wh8Var5).parentLayout;
        if (hx5Var != null) {
            hx5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) hx5Var2).i()) {
                this.e.l1 = wh8Var3;
                return;
            }
        }
        this.e.presentFragment(wh8Var3, true);
    }

    public final void b() {
        int i;
        TLMethod_account_updatePasswordSettings tLMethod_account_updatePasswordSettings = new TLMethod_account_updatePasswordSettings();
        wh8 wh8Var = this.e;
        TL_account.Password password = wh8Var.N;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            tLMethod_account_updatePasswordSettings.password = eaa.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
        tLMethod_account_updatePasswordSettings.new_settings = passwordinputsettings;
        passwordinputsettings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
        TLRPC.TL_secureSecretSettings tL_secureSecretSettings = tLMethod_account_updatePasswordSettings.new_settings.new_secure_settings;
        tL_secureSecretSettings.secure_secret = new byte[0];
        tL_secureSecretSettings.secure_algo = new TLRPC.TL_securePasswordKdfAlgoUnknown();
        TL_account.passwordInputSettings passwordinputsettings2 = tLMethod_account_updatePasswordSettings.new_settings;
        passwordinputsettings2.new_secure_settings.secure_secret_id = 0L;
        passwordinputsettings2.flags |= 4;
        i = ((e) wh8Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new jh8(this, (byte) 2));
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        if (tL_error != null) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                i = ((e) this.e).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new vb1((byte) 7, this, this.a), 8);
                return;
            }
            cn.g3(new f57(this, this.a, tL_error, (byte) 10));
            return;
        }
        Utilities.e.b(new sp7((Object) this, tLObject, (Object) this.d, this.a, (byte) 9));
    }
}
