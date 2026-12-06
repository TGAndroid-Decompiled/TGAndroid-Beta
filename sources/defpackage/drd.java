package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class drd {
    public static final zi6 i = new zi6("SessionTransController", null);
    public final re1 a;
    public gha f;
    public za1 g;
    public mha h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final ag9 c = new ag9(Looper.getMainLooper(), (byte) 3);
    public final oqd d = new oqd(this, (byte) 0);

    public drd(re1 re1Var) {
        this.a = re1Var;
    }

    public final vg9 a() {
        gha ghaVar = this.f;
        zi6 zi6Var = i;
        if (ghaVar == null) {
            zi6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        se1 c = ghaVar.c();
        if (c == null) {
            zi6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        r4f.e("Must be called from the main thread.");
        return c.j;
    }

    public final void b(int i2) {
        boolean z;
        za1 za1Var = this.g;
        if (za1Var != null) {
            za1Var.d = true;
            bb1 bb1Var = za1Var.b;
            if (bb1Var != null && bb1Var.b.cancel(true)) {
                za1Var.a = null;
                za1Var.b = null;
                za1Var.c = null;
            }
        }
        i.b("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.e), Integer.valueOf(i2));
        Iterator it = new HashSet(this.b).iterator();
        while (it.hasNext()) {
            a0f a0fVar = (a0f) it.next();
            byte b = this.e;
            switch (a0fVar.a) {
                case 0:
                    g5f.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    g5f g5fVar = (g5f) a0fVar.b;
                    g5fVar.c();
                    ahf b2 = g5fVar.c.b(g5fVar.g);
                    ogf m = pgf.m(b2.d());
                    m.c();
                    pgf.v((pgf) m.b, b);
                    m.c();
                    pgf.w((pgf) m.b, i2);
                    b2.e((pgf) m.a());
                    g5fVar.a.a((chf) b2.a(), 232);
                    g5fVar.i = false;
                    break;
                default:
                    jl8 jl8Var = new jl8(11);
                    jl8Var.b = Integer.valueOf(i2);
                    vn2 vn2Var = (vn2) a0fVar.b;
                    if (((ujd) vn2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jl8Var.c = Boolean.valueOf(z);
                    vn2.L(vn2Var, new avf(jl8Var));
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
