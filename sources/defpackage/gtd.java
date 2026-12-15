package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class gtd {
    public static final zk6 i = new zk6("SessionTransController", null);
    public final ze1 a;
    public dja f;
    public hb1 g;
    public kja h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final xh9 c = new xh9(Looper.getMainLooper(), (byte) 3);
    public final ssd d = new ssd(this, (byte) 0);

    public gtd(ze1 ze1Var) {
        this.a = ze1Var;
    }

    public final ri9 a() {
        dja djaVar = this.f;
        zk6 zk6Var = i;
        if (djaVar == null) {
            zk6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        af1 c = djaVar.c();
        if (c == null) {
            zk6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        z6f.e("Must be called from the main thread.");
        return c.j;
    }

    public final void b(int i2) {
        boolean z;
        hb1 hb1Var = this.g;
        if (hb1Var != null) {
            hb1Var.d = true;
            jb1 jb1Var = hb1Var.b;
            if (jb1Var != null && jb1Var.b.cancel(true)) {
                hb1Var.a = null;
                hb1Var.b = null;
                hb1Var.c = null;
            }
        }
        i.b("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.e), Integer.valueOf(i2));
        Iterator it = new HashSet(this.b).iterator();
        while (it.hasNext()) {
            e2f e2fVar = (e2f) it.next();
            byte b = this.e;
            switch (e2fVar.a) {
                case 0:
                    k7f.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    k7f k7fVar = (k7f) e2fVar.b;
                    k7fVar.c();
                    djf b2 = k7fVar.c.b(k7fVar.g);
                    rif m = sif.m(b2.d());
                    m.c();
                    sif.v((sif) m.b, b);
                    m.c();
                    sif.w((sif) m.b, i2);
                    b2.e((sif) m.a());
                    k7fVar.a.a((fjf) b2.a(), 232);
                    k7fVar.i = false;
                    break;
                default:
                    gn8 gn8Var = new gn8(11);
                    gn8Var.b = Integer.valueOf(i2);
                    mo2 mo2Var = (mo2) e2fVar.b;
                    if (((zld) mo2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    gn8Var.c = Boolean.valueOf(z);
                    mo2.L(mo2Var, new dxf(gn8Var));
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
