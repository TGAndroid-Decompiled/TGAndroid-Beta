package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class a78 implements RequestDelegate {
    public final boolean a;
    public final byte[] b;
    public final TL_account.getPasswordSettings c;
    public final String d;
    public final k78 e;

    public a78(k78 k78Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = k78Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        k78 k78Var = this.e;
        if (k78Var.Z == null) {
            return;
        }
        if (!this.a) {
            nic h = nic.h(k78.o0(k78Var));
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        int i = 0;
        pl.v1(this.e.Z[0]);
        k78 k78Var2 = this.e;
        k78Var2.g1 = true;
        long j = k78Var2.c;
        if (j == 0) {
            i = 8;
        }
        k78 k78Var3 = new k78(i, j, k78Var2.h, k78Var2.r, k78Var2.d, k78Var2.e, k78Var2.n, k78Var2.E, k78Var2.K);
        k78 k78Var4 = this.e;
        k78Var3.e1 = k78Var4.e1;
        k78.p0(k78Var3, k78.q0(k78Var4));
        k78 k78Var5 = this.e;
        k78Var3.f1 = k78Var5.f1;
        k78Var3.d1 = k78Var5.d1;
        k78Var3.c1 = k78Var5.c1;
        k78Var3.D1 = k78Var5.D1;
        if (k78.r0(k78Var5) != null && ((ActionBarLayout) k78.s0(this.e)).h()) {
            this.e.i1 = k78Var3;
        } else {
            this.e.presentFragment(k78Var3, true);
        }
    }

    public final void b() {
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        k78 k78Var = this.e;
        TL_account.Password password = k78Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = vy9.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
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
        ConnectionsManager.getInstance(k78.t0(k78Var)).sendRequest(this.c, new x68(this, (byte) 2));
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(k78.u0(this.e)).sendRequest(new TL_account.getPassword(), new r91((byte) 7, this, this.a), 8);
                return;
            }
            pl.e3(new dw6(this, this.a, tL_error, (byte) 9));
            return;
        }
        Utilities.e.b(new ag7(this, tLObject, this.d, this.a, (byte) 10));
    }
}
