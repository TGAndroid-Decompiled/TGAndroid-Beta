package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class p6e {
    public static final sr6 i = new sr6("SessionTransController", null);
    public final qg1 a;
    public xsa f;
    public xc1 g;
    public dta h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final rq9 c = new rq9(Looper.getMainLooper(), (byte) 3);
    public final b6e d = new b6e(this, (byte) 0);

    public p6e(qg1 qg1Var) {
        this.a = qg1Var;
    }

    public final lr9 a() {
        xsa xsaVar = this.f;
        sr6 sr6Var = i;
        if (xsaVar == null) {
            sr6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        rg1 c = xsaVar.c();
        if (c == null) {
            sr6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        zkf.e("Must be called from the main thread.");
        return c.j;
    }

    public final void b(int i2) {
        boolean z;
        xc1 xc1Var = this.g;
        if (xc1Var != null) {
            xc1Var.d = true;
            zc1 zc1Var = xc1Var.b;
            if (zc1Var != null && zc1Var.b.cancel(true)) {
                xc1Var.a = null;
                xc1Var.b = null;
                xc1Var.c = null;
            }
        }
        i.b("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.e), Integer.valueOf(i2));
        Iterator it = new HashSet(this.b).iterator();
        while (it.hasNext()) {
            mff mffVar = (mff) it.next();
            byte b = this.e;
            switch (mffVar.a) {
                case 0:
                    skf.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    skf skfVar = (skf) mffVar.b;
                    skfVar.c();
                    kwf b2 = skfVar.c.b(skfVar.g);
                    yvf m = zvf.m(b2.d());
                    m.c();
                    zvf.v((zvf) m.b, b);
                    m.c();
                    zvf.w((zvf) m.b, i2);
                    b2.e((zvf) m.a());
                    skfVar.a.a((mwf) b2.a(), 232);
                    skfVar.i = false;
                    break;
                default:
                    ov8 ov8Var = new ov8(11);
                    ov8Var.b = Integer.valueOf(i2);
                    rq2 rq2Var = (rq2) mffVar.b;
                    if (((kzd) rq2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ov8Var.c = Boolean.valueOf(z);
                    rq2.L(rq2Var, new jag(ov8Var));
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
