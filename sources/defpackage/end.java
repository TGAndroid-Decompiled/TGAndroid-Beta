package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class end {
    public static final rg6 i = new rg6("SessionTransController", null);
    public final nd1 a;
    public uda f;
    public v91 g;
    public aea h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final qc9 c = new qc9(Looper.getMainLooper(), (byte) 3);
    public final qmd d = new qmd(this, (byte) 0);

    public end(nd1 nd1Var) {
        this.a = nd1Var;
    }

    public final kd9 a() {
        uda udaVar = this.f;
        rg6 rg6Var = i;
        if (udaVar == null) {
            rg6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        od1 c = udaVar.c();
        if (c == null) {
            rg6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        r0f.e("Must be called from the main thread.");
        return c.j;
    }

    public final void b(int i2) {
        boolean z;
        v91 v91Var = this.g;
        if (v91Var != null) {
            v91Var.d = true;
            x91 x91Var = v91Var.b;
            if (x91Var != null && x91Var.b.cancel(true)) {
                v91Var.a = null;
                v91Var.b = null;
                v91Var.c = null;
            }
        }
        i.b("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.e), Integer.valueOf(i2));
        Iterator it = new HashSet(this.b).iterator();
        while (it.hasNext()) {
            fwe fweVar = (fwe) it.next();
            byte b = this.e;
            switch (fweVar.a) {
                case 0:
                    l1f.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    l1f l1fVar = (l1f) fweVar.b;
                    l1fVar.c();
                    cdf b2 = l1fVar.c.b(l1fVar.g);
                    rcf m = scf.m(b2.d());
                    m.c();
                    scf.v((scf) m.b, b);
                    m.c();
                    scf.w((scf) m.b, i2);
                    b2.e((scf) m.a());
                    l1fVar.a.a((edf) b2.a(), 232);
                    l1fVar.i = false;
                    break;
                default:
                    zh8 zh8Var = new zh8(11);
                    zh8Var.b = Integer.valueOf(i2);
                    km2 km2Var = (km2) fweVar.b;
                    if (((xfd) km2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zh8Var.c = Boolean.valueOf(z);
                    km2.K(km2Var, new crf(zh8Var));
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
