package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class o68 implements RequestDelegate {
    public final boolean a;
    public final byte[] b;
    public final uwd c;
    public final String d;
    public final x68 e;

    public o68(x68 x68Var, boolean z, byte[] bArr, uwd uwdVar, String str) {
        this.e = x68Var;
        this.a = z;
        this.b = bArr;
        this.c = uwdVar;
        this.d = str;
    }

    public final void a() {
        int i;
        fo5 fo5Var;
        fo5 fo5Var2;
        int i2;
        x68 x68Var = this.e;
        if (x68Var.c0 == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) x68Var).currentAccount;
            zhf h = zhf.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.i1;
            h.p0 = SystemClock.elapsedRealtime();
            h.n0 = bArr;
            h.o0 = bArr2;
        }
        int i3 = 0;
        pm.x1(this.e.c0[0]);
        x68 x68Var2 = this.e;
        x68Var2.j1 = true;
        long j = x68Var2.c;
        if (j == 0) {
            i3 = 8;
        }
        x68 x68Var3 = new x68(i3, j, x68Var2.h, x68Var2.r, x68Var2.d, x68Var2.e, x68Var2.n, x68Var2.H, x68Var2.N);
        x68 x68Var4 = this.e;
        x68Var3.h1 = x68Var4.h1;
        i = ((e) x68Var4).currentAccount;
        ((e) x68Var3).currentAccount = i;
        x68 x68Var5 = this.e;
        x68Var3.i1 = x68Var5.i1;
        x68Var3.g1 = x68Var5.g1;
        x68Var3.f1 = x68Var5.f1;
        x68Var3.G1 = x68Var5.G1;
        fo5Var = ((e) x68Var5).parentLayout;
        if (fo5Var != null) {
            fo5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) fo5Var2).i()) {
                this.e.l1 = x68Var3;
                return;
            }
        }
        this.e.presentFragment(x68Var3, true);
    }

    public final void b() {
        int i;
        ?? tLMethod = new TLMethod();
        x68 x68Var = this.e;
        led ledVar = x68Var.N;
        umc umcVar = ledVar.current_algo;
        if (umcVar instanceof vmc) {
            tLMethod.password = k8i.d(this.b, ledVar.srp_id, ledVar.srp_B, (vmc) umcVar);
        }
        ?? tLObject = new TLObject();
        tLMethod.new_settings = tLObject;
        tLObject.new_secure_settings = new TLObject();
        fuc fucVar = tLMethod.new_settings.new_secure_settings;
        fucVar.secure_secret = new byte[0];
        fucVar.secure_algo = new TLObject();
        med medVar = tLMethod.new_settings;
        medVar.new_secure_settings.secure_secret_id = 0L;
        medVar.flags |= 4;
        i = ((e) x68Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new l68(this, (byte) 2));
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        int i;
        if (jxbVar != null) {
            if ("SRP_ID_INVALID".equals(jxbVar.text)) {
                TLMethod<?> tLMethod = new TLMethod<>();
                i = ((e) this.e).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new x91(this, this.a, (byte) 7), 8);
                return;
            }
            pm.h3(new pv6(this, this.a, jxbVar, (byte) 10));
            return;
        }
        Utilities.e.b(new jf7((Object) this, tLObject, (Object) this.d, this.a, (byte) 9));
    }
}
