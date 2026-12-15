package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class qtd {
    public static final bl6 i = new bl6("SessionTransController", null);
    public final ze1 a;
    public gja f;
    public hb1 g;
    public nja h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final ai9 c = new ai9(Looper.getMainLooper(), (byte) 3);
    public final ctd d = new ctd(this, (byte) 0);

    public qtd(ze1 ze1Var) {
        this.a = ze1Var;
    }

    public final ui9 a() {
        gja gjaVar = this.f;
        bl6 bl6Var = i;
        if (gjaVar == null) {
            bl6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        af1 c = gjaVar.c();
        if (c == null) {
            bl6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        j7f.e("Must be called from the main thread.");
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
            o2f o2fVar = (o2f) it.next();
            byte b = this.e;
            switch (o2fVar.a) {
                case 0:
                    u7f.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    u7f u7fVar = (u7f) o2fVar.b;
                    u7fVar.c();
                    njf b2 = u7fVar.c.b(u7fVar.g);
                    bjf m = cjf.m(b2.d());
                    m.c();
                    cjf.v((cjf) m.b, b);
                    m.c();
                    cjf.w((cjf) m.b, i2);
                    b2.e((cjf) m.a());
                    u7fVar.a.a((pjf) b2.a(), 232);
                    u7fVar.i = false;
                    break;
                default:
                    jn8 jn8Var = new jn8(11);
                    jn8Var.b = Integer.valueOf(i2);
                    mo2 mo2Var = (mo2) o2fVar.b;
                    if (((imd) mo2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jn8Var.c = Boolean.valueOf(z);
                    mo2.L(mo2Var, new nxf(jn8Var));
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
