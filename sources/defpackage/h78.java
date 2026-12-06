package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class h78 implements RequestDelegate {
    public final boolean a;
    public final byte[] b;
    public final TL_account.getPasswordSettings c;
    public final String d;
    public final r78 e;

    public h78(r78 r78Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = r78Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        r78 r78Var = this.e;
        if (r78Var.Z == null) {
            return;
        }
        if (!this.a) {
            uic h = uic.h(r78.o0(r78Var));
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        int i = 0;
        ul.v1(this.e.Z[0]);
        r78 r78Var2 = this.e;
        r78Var2.g1 = true;
        long j = r78Var2.c;
        if (j == 0) {
            i = 8;
        }
        r78 r78Var3 = new r78(i, j, r78Var2.h, r78Var2.r, r78Var2.d, r78Var2.e, r78Var2.n, r78Var2.E, r78Var2.K);
        r78 r78Var4 = this.e;
        r78Var3.e1 = r78Var4.e1;
        r78.p0(r78Var3, r78.q0(r78Var4));
        r78 r78Var5 = this.e;
        r78Var3.f1 = r78Var5.f1;
        r78Var3.d1 = r78Var5.d1;
        r78Var3.c1 = r78Var5.c1;
        r78Var3.D1 = r78Var5.D1;
        if (r78.r0(r78Var5) != null && ((ActionBarLayout) r78.s0(this.e)).h()) {
            this.e.i1 = r78Var3;
        } else {
            this.e.presentFragment(r78Var3, true);
        }
    }

    public final void b() {
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        r78 r78Var = this.e;
        TL_account.Password password = r78Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = gz9.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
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
        ConnectionsManager.getInstance(r78.t0(r78Var)).sendRequest(this.c, new e78(this, (byte) 2));
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(r78.u0(this.e)).sendRequest(new TL_account.getPassword(), new w91((byte) 7, this, this.a), 8);
                return;
            }
            ul.e3(new jw6(this, this.a, tL_error, (byte) 10));
            return;
        }
        Utilities.e.b(new hg7(this, tLObject, this.d, this.a, (byte) 10));
    }
}
