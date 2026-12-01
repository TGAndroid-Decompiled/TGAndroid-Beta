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
public final class a58 implements RequestDelegate {
    public final boolean a;
    public final byte[] b;
    public final TL_account.getPasswordSettings c;
    public final String d;
    public final l58 e;

    public a58(l58 l58Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = l58Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        int i;
        wn5 wn5Var;
        wn5 wn5Var2;
        int i2;
        l58 l58Var = this.e;
        if (l58Var.Z == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) l58Var).currentAccount;
            dgc h = dgc.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        int i3 = 0;
        gl.u1(this.e.Z[0]);
        l58 l58Var2 = this.e;
        l58Var2.g1 = true;
        long j = l58Var2.c;
        if (j == 0) {
            i3 = 8;
        }
        l58 l58Var3 = new l58(i3, j, l58Var2.h, l58Var2.r, l58Var2.d, l58Var2.e, l58Var2.n, l58Var2.E, l58Var2.K);
        l58 l58Var4 = this.e;
        l58Var3.e1 = l58Var4.e1;
        i = ((e) l58Var4).currentAccount;
        ((e) l58Var3).currentAccount = i;
        l58 l58Var5 = this.e;
        l58Var3.f1 = l58Var5.f1;
        l58Var3.d1 = l58Var5.d1;
        l58Var3.c1 = l58Var5.c1;
        l58Var3.D1 = l58Var5.D1;
        wn5Var = ((e) l58Var5).parentLayout;
        if (wn5Var != null) {
            wn5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) wn5Var2).h()) {
                this.e.i1 = l58Var3;
                return;
            }
        }
        this.e.presentFragment(l58Var3, true);
    }

    public final void b() {
        int i;
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        l58 l58Var = this.e;
        TL_account.Password password = l58Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = yw9.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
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
        i = ((e) l58Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new x48(this, (byte) 2));
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        if (tL_error != null) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                TL_account.getPassword getpassword = new TL_account.getPassword();
                i = ((e) this.e).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(getpassword, new e91((byte) 7, this, this.a), 8);
                return;
            }
            gl.d3(new yu6(this, this.a, tL_error, (byte) 9));
            return;
        }
        Utilities.e.c(new we7(this, tLObject, this.d, this.a, (byte) 8));
    }
}
