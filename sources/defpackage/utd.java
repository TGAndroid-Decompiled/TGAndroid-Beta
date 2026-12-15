package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class utd {
    public static final el6 i = new el6("SessionTransController", null);
    public final ze1 a;
    public jja f;
    public hb1 g;
    public qja h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final di9 c = new di9(Looper.getMainLooper(), (byte) 3);
    public final gtd d = new gtd(this, (byte) 0);

    public utd(ze1 ze1Var) {
        this.a = ze1Var;
    }

    public final xi9 a() {
        jja jjaVar = this.f;
        el6 el6Var = i;
        if (jjaVar == null) {
            el6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        af1 c = jjaVar.c();
        if (c == null) {
            el6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        n7f.e("Must be called from the main thread.");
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
            s2f s2fVar = (s2f) it.next();
            byte b = this.e;
            switch (s2fVar.a) {
                case 0:
                    y7f.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    y7f y7fVar = (y7f) s2fVar.b;
                    y7fVar.c();
                    rjf b2 = y7fVar.c.b(y7fVar.g);
                    fjf m = gjf.m(b2.d());
                    m.c();
                    gjf.v((gjf) m.b, b);
                    m.c();
                    gjf.w((gjf) m.b, i2);
                    b2.e((gjf) m.a());
                    y7fVar.a.a((tjf) b2.a(), 232);
                    y7fVar.i = false;
                    break;
                default:
                    mn8 mn8Var = new mn8(11);
                    mn8Var.b = Integer.valueOf(i2);
                    mo2 mo2Var = (mo2) s2fVar.b;
                    if (((mmd) mo2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    mn8Var.c = Boolean.valueOf(z);
                    mo2.L(mo2Var, new rxf(mn8Var));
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
