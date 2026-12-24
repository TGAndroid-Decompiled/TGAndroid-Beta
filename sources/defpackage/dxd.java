package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class dxd {
    public static final ql6 i = new ql6("SessionTransController", null);
    public final ve1 a;
    public fla f;
    public eb1 g;
    public nla h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final yj9 c = new yj9(Looper.getMainLooper(), (byte) 3);
    public final pwd d = new pwd(this, (byte) 0);

    public dxd(ve1 ve1Var) {
        this.a = ve1Var;
    }

    public final sk9 a() {
        fla flaVar = this.f;
        ql6 ql6Var = i;
        if (flaVar == null) {
            ql6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        we1 c = flaVar.c();
        if (c == null) {
            ql6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        raf.e("Must be called from the main thread.");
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
            a6f a6fVar = (a6f) it.next();
            byte b = this.e;
            switch (a6fVar.a) {
                case 0:
                    gbf.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    gbf gbfVar = (gbf) a6fVar.b;
                    gbfVar.c();
                    zmf b2 = gbfVar.c.b(gbfVar.g);
                    nmf m = omf.m(b2.d());
                    m.c();
                    omf.v((omf) m.b, b);
                    m.c();
                    omf.w((omf) m.b, i2);
                    b2.e((omf) m.a());
                    gbfVar.a.a((bnf) b2.a(), 232);
                    gbfVar.i = false;
                    break;
                default:
                    cp8 cp8Var = new cp8(11);
                    cp8Var.b = Integer.valueOf(i2);
                    ko2 ko2Var = (ko2) a6fVar.b;
                    if (((upd) ko2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    cp8Var.c = Boolean.valueOf(z);
                    ko2.J(ko2Var, new z0g(cp8Var));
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
