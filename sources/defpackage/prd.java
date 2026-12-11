package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class prd {
    public static final dk6 i = new dk6("SessionTransController", null);
    public final ve1 a;
    public tha f;
    public eb1 g;
    public zha h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final vg9 c = new vg9(Looper.getMainLooper(), (byte) 3);
    public final ard d = new ard(this, (byte) 0);

    public prd(ve1 ve1Var) {
        this.a = ve1Var;
    }

    public final ph9 a() {
        tha thaVar = this.f;
        dk6 dk6Var = i;
        if (thaVar == null) {
            dk6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        we1 c = thaVar.c();
        if (c == null) {
            dk6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        f5f.e("Must be called from the main thread.");
        return c.j;
    }

    public final void b(int i2) {
        boolean z;
        eb1 eb1Var = this.g;
        if (eb1Var != null) {
            eb1Var.d = true;
            gb1 gb1Var = eb1Var.b;
            if (gb1Var != null && gb1Var.b.cancel(true)) {
                eb1Var.a = null;
                eb1Var.b = null;
                eb1Var.c = null;
            }
        }
        i.b("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.e), Integer.valueOf(i2));
        Iterator it = new HashSet(this.b).iterator();
        while (it.hasNext()) {
            l0f l0fVar = (l0f) it.next();
            byte b = this.e;
            switch (l0fVar.a) {
                case 0:
                    r5f.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    r5f r5fVar = (r5f) l0fVar.b;
                    r5fVar.c();
                    lhf b2 = r5fVar.c.b(r5fVar.g);
                    zgf m = ahf.m(b2.d());
                    m.c();
                    ahf.v((ahf) m.b, b);
                    m.c();
                    ahf.w((ahf) m.b, i2);
                    b2.e((ahf) m.a());
                    r5fVar.a.a((nhf) b2.a(), 232);
                    r5fVar.i = false;
                    break;
                default:
                    gm8 gm8Var = new gm8(11);
                    gm8Var.b = Integer.valueOf(i2);
                    ao2 ao2Var = (ao2) l0fVar.b;
                    if (((fkd) ao2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    gm8Var.c = Boolean.valueOf(z);
                    ao2.L(ao2Var, new lvf(gm8Var));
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
