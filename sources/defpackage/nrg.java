package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class nrg {
    public static final ii6 i = new ii6("SessionTransController", null);
    public final ne1 a;
    public tda f;
    public va1 g;
    public zda h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final od9 c = new od9(Looper.getMainLooper(), (byte) 3);
    public final zqg d = new zqg(this, (byte) 0);

    public nrg(ne1 ne1Var) {
        this.a = ne1Var;
    }

    public final ie9 a() {
        tda tdaVar = this.f;
        ii6 ii6Var = i;
        if (tdaVar == null) {
            ii6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        oe1 c = tdaVar.c();
        if (c == null) {
            ii6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        z6i.e("Must be called from the main thread.");
        return c.j;
    }

    public final void b(int i2) {
        boolean z;
        va1 va1Var = this.g;
        if (va1Var != null) {
            va1Var.d = true;
            xa1 xa1Var = va1Var.b;
            if (xa1Var != null && xa1Var.b.cancel(true)) {
                va1Var.a = null;
                va1Var.b = null;
                va1Var.c = null;
            }
        }
        i.b("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.e), Integer.valueOf(i2));
        Iterator it = new HashSet(this.b).iterator();
        while (it.hasNext()) {
            h0i h0iVar = (h0i) it.next();
            byte b = this.e;
            switch (h0iVar.a) {
                case 0:
                    n5i.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    n5i n5iVar = (n5i) h0iVar.b;
                    n5iVar.c();
                    ehi b2 = n5iVar.c.b(n5iVar.g);
                    sgi m = tgi.m(b2.d());
                    m.c();
                    tgi.v((tgi) m.b, b);
                    m.c();
                    tgi.w((tgi) m.b, i2);
                    b2.e((tgi) m.a());
                    n5iVar.a.a((ghi) b2.a(), 232);
                    n5iVar.i = false;
                    break;
                default:
                    yj8 yj8Var = new yj8(11);
                    yj8Var.b = Integer.valueOf(i2);
                    hm2 hm2Var = (hm2) h0iVar.b;
                    if (((hkg) hm2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yj8Var.c = Boolean.valueOf(z);
                    hm2.Q(hm2Var, new cvi(yj8Var));
                    break;
            }
        }
        c();
    }

    public final void c() {
        this.c.removeCallbacks(this.d);
        this.e = (byte) 0;
        this.h = null;
    }
}
