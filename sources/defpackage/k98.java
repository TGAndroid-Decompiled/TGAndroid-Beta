package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class k98 implements RequestDelegate {
    public final boolean a;
    public final byte[] b;
    public final TL_account.getPasswordSettings c;
    public final String d;
    public final u98 e;

    public k98(u98 u98Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = u98Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        u98 u98Var = this.e;
        if (u98Var.Z == null) {
            return;
        }
        if (!this.a) {
            ilc h = ilc.h(u98.p0(u98Var));
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        int i = 0;
        bm.w1(this.e.Z[0]);
        u98 u98Var2 = this.e;
        u98Var2.g1 = true;
        long j = u98Var2.c;
        if (j == 0) {
            i = 8;
        }
        u98 u98Var3 = new u98(i, j, u98Var2.h, u98Var2.r, u98Var2.d, u98Var2.e, u98Var2.n, u98Var2.E, u98Var2.K);
        u98 u98Var4 = this.e;
        u98Var3.e1 = u98Var4.e1;
        u98.q0(u98Var3, u98.r0(u98Var4));
        u98 u98Var5 = this.e;
        u98Var3.f1 = u98Var5.f1;
        u98Var3.d1 = u98Var5.d1;
        u98Var3.c1 = u98Var5.c1;
        u98Var3.D1 = u98Var5.D1;
        if (u98.s0(u98Var5) != null && ((ActionBarLayout) u98.t0(this.e)).h()) {
            this.e.i1 = u98Var3;
        } else {
            this.e.presentFragment(u98Var3, true);
        }
    }

    public final void b() {
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        u98 u98Var = this.e;
        TL_account.Password password = u98Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = e1a.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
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
        ConnectionsManager.getInstance(u98.u0(u98Var)).sendRequest(this.c, new h98(this, (byte) 2));
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(u98.v0(this.e)).sendRequest(new TL_account.getPassword(), new fa1((byte) 7, this, this.a), 8);
                return;
            }
            bm.f3(new ky6(this, this.a, tL_error, (byte) 9));
            return;
        }
        Utilities.e.b(new qi7((Object) this, tLObject, (Object) this.d, this.a, (byte) 9));
    }
}
