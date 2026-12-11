package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class c88 implements RequestDelegate {
    public final boolean a;
    public final byte[] b;
    public final TL_account.getPasswordSettings c;
    public final String d;
    public final m88 e;

    public c88(m88 m88Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = m88Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        m88 m88Var = this.e;
        if (m88Var.Z == null) {
            return;
        }
        if (!this.a) {
            djc h = djc.h(m88.p0(m88Var));
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        int i = 0;
        am.w1(this.e.Z[0]);
        m88 m88Var2 = this.e;
        m88Var2.g1 = true;
        long j = m88Var2.c;
        if (j == 0) {
            i = 8;
        }
        m88 m88Var3 = new m88(i, j, m88Var2.h, m88Var2.r, m88Var2.d, m88Var2.e, m88Var2.n, m88Var2.E, m88Var2.K);
        m88 m88Var4 = this.e;
        m88Var3.e1 = m88Var4.e1;
        m88.q0(m88Var3, m88.r0(m88Var4));
        m88 m88Var5 = this.e;
        m88Var3.f1 = m88Var5.f1;
        m88Var3.d1 = m88Var5.d1;
        m88Var3.c1 = m88Var5.c1;
        m88Var3.D1 = m88Var5.D1;
        if (m88.s0(m88Var5) != null && ((ActionBarLayout) m88.t0(this.e)).h()) {
            this.e.i1 = m88Var3;
        } else {
            this.e.presentFragment(m88Var3, true);
        }
    }

    public final void b() {
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        m88 m88Var = this.e;
        TL_account.Password password = m88Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = sz9.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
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
        ConnectionsManager.getInstance(m88.u0(m88Var)).sendRequest(this.c, new z78(this, (byte) 2));
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(m88.v0(this.e)).sendRequest(new TL_account.getPassword(), new ca1((byte) 7, this, this.a), 8);
                return;
            }
            am.f3(new jx6(this, this.a, tL_error, (byte) 9));
            return;
        }
        Utilities.e.b(new nh7((Object) this, tLObject, (Object) this.d, this.a, (byte) 9));
    }
}
