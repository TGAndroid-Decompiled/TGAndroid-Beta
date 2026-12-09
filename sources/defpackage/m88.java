package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class m88 implements RequestDelegate {
    public final boolean a;
    public final byte[] b;
    public final TL_account.getPasswordSettings c;
    public final String d;
    public final w88 e;

    public m88(w88 w88Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = w88Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        w88 w88Var = this.e;
        if (w88Var.Z == null) {
            return;
        }
        if (!this.a) {
            njc h = njc.h(w88.o0(w88Var));
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        int i = 0;
        bm.w1(this.e.Z[0]);
        w88 w88Var2 = this.e;
        w88Var2.g1 = true;
        long j = w88Var2.c;
        if (j == 0) {
            i = 8;
        }
        w88 w88Var3 = new w88(i, j, w88Var2.h, w88Var2.r, w88Var2.d, w88Var2.e, w88Var2.n, w88Var2.E, w88Var2.K);
        w88 w88Var4 = this.e;
        w88Var3.e1 = w88Var4.e1;
        w88.p0(w88Var3, w88.q0(w88Var4));
        w88 w88Var5 = this.e;
        w88Var3.f1 = w88Var5.f1;
        w88Var3.d1 = w88Var5.d1;
        w88Var3.c1 = w88Var5.c1;
        w88Var3.D1 = w88Var5.D1;
        if (w88.r0(w88Var5) != null && ((ActionBarLayout) w88.s0(this.e)).h()) {
            this.e.i1 = w88Var3;
        } else {
            this.e.presentFragment(w88Var3, true);
        }
    }

    public final void b() {
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        w88 w88Var = this.e;
        TL_account.Password password = w88Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = b0a.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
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
        ConnectionsManager.getInstance(w88.t0(w88Var)).sendRequest(this.c, new j88(this, (byte) 2));
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(w88.u0(this.e)).sendRequest(new TL_account.getPassword(), new ca1((byte) 7, this, this.a), 8);
                return;
            }
            bm.f3(new ox6(this, this.a, tL_error, (byte) 10));
            return;
        }
        Utilities.e.b(new nh7(this, tLObject, this.d, this.a, (byte) 10));
    }
}
