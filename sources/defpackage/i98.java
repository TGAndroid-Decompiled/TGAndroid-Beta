package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class i98 implements RequestDelegate {
    public final boolean a;
    public final byte[] b;
    public final TL_account.getPasswordSettings c;
    public final String d;
    public final s98 e;

    public i98(s98 s98Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = s98Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        s98 s98Var = this.e;
        if (s98Var.Z == null) {
            return;
        }
        if (!this.a) {
            glc h = glc.h(s98.p0(s98Var));
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        int i = 0;
        bm.w1(this.e.Z[0]);
        s98 s98Var2 = this.e;
        s98Var2.g1 = true;
        long j = s98Var2.c;
        if (j == 0) {
            i = 8;
        }
        s98 s98Var3 = new s98(i, j, s98Var2.h, s98Var2.r, s98Var2.d, s98Var2.e, s98Var2.n, s98Var2.E, s98Var2.K);
        s98 s98Var4 = this.e;
        s98Var3.e1 = s98Var4.e1;
        s98.q0(s98Var3, s98.r0(s98Var4));
        s98 s98Var5 = this.e;
        s98Var3.f1 = s98Var5.f1;
        s98Var3.d1 = s98Var5.d1;
        s98Var3.c1 = s98Var5.c1;
        s98Var3.D1 = s98Var5.D1;
        if (s98.s0(s98Var5) != null && ((ActionBarLayout) s98.t0(this.e)).h()) {
            this.e.i1 = s98Var3;
        } else {
            this.e.presentFragment(s98Var3, true);
        }
    }

    public final void b() {
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        s98 s98Var = this.e;
        TL_account.Password password = s98Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = c1a.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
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
        ConnectionsManager.getInstance(s98.u0(s98Var)).sendRequest(this.c, new f98(this, (byte) 2));
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(s98.v0(this.e)).sendRequest(new TL_account.getPassword(), new fa1((byte) 7, this, this.a), 8);
                return;
            }
            bm.f3(new iy6(this, this.a, tL_error, (byte) 9));
            return;
        }
        Utilities.e.b(new oi7((Object) this, tLObject, (Object) this.d, this.a, (byte) 9));
    }
}
