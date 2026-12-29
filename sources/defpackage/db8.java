package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class db8 implements RequestDelegate {
    public final boolean a;
    public final byte[] b;
    public final snd c;
    public final String d;
    public final mb8 e;

    public db8(mb8 mb8Var, boolean z, byte[] bArr, snd sndVar, String str) {
        this.e = mb8Var;
        this.a = z;
        this.b = bArr;
        this.c = sndVar;
        this.d = str;
    }

    public final void a() {
        int i;
        lr5 lr5Var;
        lr5 lr5Var2;
        int i2;
        mb8 mb8Var = this.e;
        if (mb8Var.c0 == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) mb8Var).currentAccount;
            t9f h = t9f.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.i1;
            h.p0 = SystemClock.elapsedRealtime();
            h.n0 = bArr;
            h.o0 = bArr2;
        }
        int i3 = 0;
        nm.x1(this.e.c0[0]);
        mb8 mb8Var2 = this.e;
        mb8Var2.j1 = true;
        long j = mb8Var2.c;
        if (j == 0) {
            i3 = 8;
        }
        mb8 mb8Var3 = new mb8(i3, j, mb8Var2.h, mb8Var2.r, mb8Var2.d, mb8Var2.e, mb8Var2.n, mb8Var2.H, mb8Var2.N);
        mb8 mb8Var4 = this.e;
        mb8Var3.h1 = mb8Var4.h1;
        i = ((e) mb8Var4).currentAccount;
        ((e) mb8Var3).currentAccount = i;
        mb8 mb8Var5 = this.e;
        mb8Var3.i1 = mb8Var5.i1;
        mb8Var3.g1 = mb8Var5.g1;
        mb8Var3.f1 = mb8Var5.f1;
        mb8Var3.G1 = mb8Var5.G1;
        lr5Var = ((e) mb8Var5).parentLayout;
        if (lr5Var != null) {
            lr5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) lr5Var2).i()) {
                this.e.l1 = mb8Var3;
                return;
            }
        }
        this.e.presentFragment(mb8Var3, true);
    }

    public final void b() {
        int i;
        ?? tLMethod = new TLMethod();
        mb8 mb8Var = this.e;
        j6d j6dVar = mb8Var.N;
        nkc nkcVar = j6dVar.current_algo;
        if (nkcVar instanceof okc) {
            tLMethod.password = i0i.d(this.b, j6dVar.srp_id, j6dVar.srp_B, (okc) nkcVar);
        }
        ?? tLObject = new TLObject();
        tLMethod.new_settings = tLObject;
        tLObject.new_secure_settings = new TLObject();
        wpc wpcVar = tLMethod.new_settings.new_secure_settings;
        wpcVar.secure_secret = new byte[0];
        wpcVar.secure_algo = new TLObject();
        k6d k6dVar = tLMethod.new_settings;
        k6dVar.new_secure_settings.secure_secret_id = 0L;
        k6dVar.flags |= 4;
        i = ((e) mb8Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new ab8(this, (byte) 2));
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        if (tL_error != null) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                TLMethod<?> tLMethod = new TLMethod<>();
                i = ((e) this.e).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new la1(this, this.a, (byte) 7), 8);
                return;
            }
            nm.h3(new kz6(this, this.a, tL_error, (byte) 10));
            return;
        }
        Utilities.e.b(new pj7((Object) this, tLObject, (Object) this.d, this.a, (byte) 9));
    }
}
