package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class iod {
    public static final ph6 i = new ph6("SessionTransController", null);
    public final zd1 a;
    public yea f;
    public ha1 g;
    public efa h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final ud9 c = new ud9(Looper.getMainLooper(), (byte) 3);
    public final und d = new und(this, (byte) 0);

    public iod(zd1 zd1Var) {
        this.a = zd1Var;
    }

    public final oe9 a() {
        yea yeaVar = this.f;
        ph6 ph6Var = i;
        if (yeaVar == null) {
            ph6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        ae1 c = yeaVar.c();
        if (c == null) {
            ph6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        w1f.e("Must be called from the main thread.");
        return c.j;
    }

    public final void b(int i2) {
        boolean z;
        ha1 ha1Var = this.g;
        if (ha1Var != null) {
            ha1Var.d = true;
            ja1 ja1Var = ha1Var.b;
            if (ja1Var != null && ja1Var.b.cancel(true)) {
                ha1Var.a = null;
                ha1Var.b = null;
                ha1Var.c = null;
            }
        }
        i.b("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.e), Integer.valueOf(i2));
        Iterator it = new HashSet(this.b).iterator();
        while (it.hasNext()) {
            hxe hxeVar = (hxe) it.next();
            byte b = this.e;
            switch (hxeVar.a) {
                case 0:
                    n2f.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    n2f n2fVar = (n2f) hxeVar.b;
                    n2fVar.c();
                    eef b2 = n2fVar.c.b(n2fVar.g);
                    tdf m = udf.m(b2.d());
                    m.c();
                    udf.v((udf) m.b, b);
                    m.c();
                    udf.w((udf) m.b, i2);
                    b2.e((udf) m.a());
                    n2fVar.a.a((gef) b2.a(), 232);
                    n2fVar.i = false;
                    break;
                default:
                    dj8 dj8Var = new dj8(11);
                    dj8Var.b = Integer.valueOf(i2);
                    dn2 dn2Var = (dn2) hxeVar.b;
                    if (((ahd) dn2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dj8Var.c = Boolean.valueOf(z);
                    dn2.L(dn2Var, new esf(dj8Var));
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
