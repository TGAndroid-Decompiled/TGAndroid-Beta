package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class h98 implements RequestDelegate {
    public final boolean a;
    public final byte[] b;
    public final TL_account.getPasswordSettings c;
    public final String d;
    public final r98 e;

    public h98(r98 r98Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = r98Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        r98 r98Var = this.e;
        if (r98Var.Z == null) {
            return;
        }
        if (!this.a) {
            dlc h = dlc.h(r98.p0(r98Var));
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        int i = 0;
        bm.w1(this.e.Z[0]);
        r98 r98Var2 = this.e;
        r98Var2.g1 = true;
        long j = r98Var2.c;
        if (j == 0) {
            i = 8;
        }
        r98 r98Var3 = new r98(i, j, r98Var2.h, r98Var2.r, r98Var2.d, r98Var2.e, r98Var2.n, r98Var2.E, r98Var2.K);
        r98 r98Var4 = this.e;
        r98Var3.e1 = r98Var4.e1;
        r98.q0(r98Var3, r98.r0(r98Var4));
        r98 r98Var5 = this.e;
        r98Var3.f1 = r98Var5.f1;
        r98Var3.d1 = r98Var5.d1;
        r98Var3.c1 = r98Var5.c1;
        r98Var3.D1 = r98Var5.D1;
        if (r98.s0(r98Var5) != null && ((ActionBarLayout) r98.t0(this.e)).h()) {
            this.e.i1 = r98Var3;
        } else {
            this.e.presentFragment(r98Var3, true);
        }
    }

    public final void b() {
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        r98 r98Var = this.e;
        TL_account.Password password = r98Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = b1a.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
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
        ConnectionsManager.getInstance(r98.u0(r98Var)).sendRequest(this.c, new e98(this, (byte) 2));
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(r98.v0(this.e)).sendRequest(new TL_account.getPassword(), new fa1((byte) 7, this, this.a), 8);
                return;
            }
            bm.f3(new hy6(this, this.a, tL_error, (byte) 9));
            return;
        }
        Utilities.e.b(new ni7((Object) this, tLObject, (Object) this.d, this.a, (byte) 9));
    }
}
