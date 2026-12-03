package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class ipd {
    public static final ki6 i = new ki6("SessionTransController", null);
    public final me1 a;
    public ofa f;
    public ua1 g;
    public ufa h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final le9 c = new le9(Looper.getMainLooper(), (byte) 3);
    public final uod d = new uod(this, (byte) 0);

    public ipd(me1 me1Var) {
        this.a = me1Var;
    }

    public final ff9 a() {
        ofa ofaVar = this.f;
        ki6 ki6Var = i;
        if (ofaVar == null) {
            ki6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        ne1 c = ofaVar.c();
        if (c == null) {
            ki6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        u2f.e("Must be called from the main thread.");
        return c.j;
    }

    public final void b(int i2) {
        boolean z;
        ua1 ua1Var = this.g;
        if (ua1Var != null) {
            ua1Var.d = true;
            wa1 wa1Var = ua1Var.b;
            if (wa1Var != null && wa1Var.b.cancel(true)) {
                ua1Var.a = null;
                ua1Var.b = null;
                ua1Var.c = null;
            }
        }
        i.b("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.e), Integer.valueOf(i2));
        Iterator it = new HashSet(this.b).iterator();
        while (it.hasNext()) {
            fye fyeVar = (fye) it.next();
            byte b = this.e;
            switch (fyeVar.a) {
                case 0:
                    l3f.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    l3f l3fVar = (l3f) fyeVar.b;
                    l3fVar.c();
                    eff b2 = l3fVar.c.b(l3fVar.g);
                    tef m = uef.m(b2.d());
                    m.c();
                    uef.v((uef) m.b, b);
                    m.c();
                    uef.w((uef) m.b, i2);
                    b2.e((uef) m.a());
                    l3fVar.a.a((gff) b2.a(), 232);
                    l3fVar.i = false;
                    break;
                default:
                    vj8 vj8Var = new vj8(11);
                    vj8Var.b = Integer.valueOf(i2);
                    sn2 sn2Var = (sn2) fyeVar.b;
                    if (((zhd) sn2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    vj8Var.c = Boolean.valueOf(z);
                    sn2.L(sn2Var, new etf(vj8Var));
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
