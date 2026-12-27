package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class hh8 implements RequestDelegate {
    public final boolean a;
    public final byte[] b;
    public final qsc c;
    public final String d;
    public final rh8 e;

    public hh8(rh8 rh8Var, boolean z, byte[] bArr, qsc qscVar, String str) {
        this.e = rh8Var;
        this.a = z;
        this.b = bArr;
        this.c = qscVar;
        this.d = str;
    }

    public final void a() {
        int i;
        yw5 yw5Var;
        yw5 yw5Var2;
        int i2;
        rh8 rh8Var = this.e;
        if (rh8Var.c0 == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) rh8Var).currentAccount;
            mfe h = mfe.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.i1;
            h.p0 = SystemClock.elapsedRealtime();
            h.n0 = bArr;
            h.o0 = bArr2;
        }
        int i3 = 0;
        an.x1(this.e.c0[0]);
        rh8 rh8Var2 = this.e;
        rh8Var2.j1 = true;
        long j = rh8Var2.c;
        if (j == 0) {
            i3 = 8;
        }
        rh8 rh8Var3 = new rh8(i3, j, rh8Var2.h, rh8Var2.r, rh8Var2.d, rh8Var2.e, rh8Var2.n, rh8Var2.H, rh8Var2.N);
        rh8 rh8Var4 = this.e;
        rh8Var3.h1 = rh8Var4.h1;
        i = ((e) rh8Var4).currentAccount;
        ((e) rh8Var3).currentAccount = i;
        rh8 rh8Var5 = this.e;
        rh8Var3.i1 = rh8Var5.i1;
        rh8Var3.g1 = rh8Var5.g1;
        rh8Var3.f1 = rh8Var5.f1;
        rh8Var3.G1 = rh8Var5.G1;
        yw5Var = ((e) rh8Var5).parentLayout;
        if (yw5Var != null) {
            yw5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) yw5Var2).i()) {
                this.e.l1 = rh8Var3;
                return;
            }
        }
        this.e.presentFragment(rh8Var3, true);
    }

    public final void b() {
        int i;
        ?? tLMethod = new TLMethod();
        rh8 rh8Var = this.e;
        TL_account.Password password = rh8Var.N;
        n6c n6cVar = password.current_algo;
        if (n6cVar instanceof o6c) {
            tLMethod.password = c6h.d(this.b, password.srp_id, password.srp_B, (o6c) n6cVar);
        }
        TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
        tLMethod.new_settings = passwordinputsettings;
        passwordinputsettings.new_secure_settings = new TLObject();
        g8c g8cVar = tLMethod.new_settings.new_secure_settings;
        g8cVar.secure_secret = new byte[0];
        g8cVar.secure_algo = new TLObject();
        TL_account.passwordInputSettings passwordinputsettings2 = tLMethod.new_settings;
        passwordinputsettings2.new_secure_settings.secure_secret_id = 0L;
        passwordinputsettings2.flags |= 4;
        i = ((e) rh8Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new eh8(this, (byte) 2));
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        if (tL_error != null) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                TLMethod<?> tLMethod = new TLMethod<>();
                i = ((e) this.e).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new pb1((byte) 7, this, this.a), 8);
                return;
            }
            an.h3(new y47(this, this.a, tL_error, (byte) 10));
            return;
        }
        Utilities.e.b(new np7((Object) this, tLObject, (Object) this.d, this.a, (byte) 9));
    }
}
