package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class p28 implements RequestDelegate {
    public final boolean a;
    public final byte[] b;
    public final TL_account.getPasswordSettings c;
    public final String d;
    public final z28 e;

    public p28(z28 z28Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = z28Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        z28 z28Var = this.e;
        if (z28Var.Z == null) {
            return;
        }
        if (!this.a) {
            pdc h = pdc.h(z28.m0(z28Var));
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        int i = 0;
        gl.u1(this.e.Z[0]);
        z28 z28Var2 = this.e;
        z28Var2.g1 = true;
        long j = z28Var2.c;
        if (j == 0) {
            i = 8;
        }
        z28 z28Var3 = new z28(i, j, z28Var2.h, z28Var2.r, z28Var2.d, z28Var2.e, z28Var2.n, z28Var2.E, z28Var2.K);
        z28 z28Var4 = this.e;
        z28Var3.e1 = z28Var4.e1;
        z28.n0(z28Var3, z28.o0(z28Var4));
        z28 z28Var5 = this.e;
        z28Var3.f1 = z28Var5.f1;
        z28Var3.d1 = z28Var5.d1;
        z28Var3.c1 = z28Var5.c1;
        z28Var3.D1 = z28Var5.D1;
        if (z28.p0(z28Var5) != null && ((ActionBarLayout) z28.q0(this.e)).h()) {
            this.e.i1 = z28Var3;
        } else {
            this.e.presentFragment(z28Var3, true);
        }
    }

    public final void b() {
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        z28 z28Var = this.e;
        TL_account.Password password = z28Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = nu9.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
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
        ConnectionsManager.getInstance(z28.r0(z28Var)).sendRequest(this.c, new m28(this, (byte) 2));
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(z28.s0(this.e)).sendRequest(new TL_account.getPassword(), new s81((byte) 7, this, this.a), 8);
                return;
            }
            gl.d3(new zs6(this, this.a, tL_error, (byte) 9));
            return;
        }
        Utilities.e.c(new tc7(this, tLObject, this.d, this.a, (byte) 8));
    }
}
