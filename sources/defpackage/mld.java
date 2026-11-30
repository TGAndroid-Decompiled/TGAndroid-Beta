package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class mld {
    public static final mf6 i = new mf6("SessionTransController", null);
    public final nd1 a;
    public oca f;
    public v91 g;
    public uca h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final jb9 c = new jb9(Looper.getMainLooper(), (byte) 3);
    public final ykd d = new ykd(this, (byte) 0);

    public mld(nd1 nd1Var) {
        this.a = nd1Var;
    }

    public final dc9 a() {
        oca ocaVar = this.f;
        mf6 mf6Var = i;
        if (ocaVar == null) {
            mf6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        od1 c = ocaVar.c();
        if (c == null) {
            mf6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        vye.e("Must be called from the main thread.");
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
            mue mueVar = (mue) it.next();
            byte b = this.e;
            switch (mueVar.a) {
                case 0:
                    sze.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    sze szeVar = (sze) mueVar.b;
                    szeVar.c();
                    kbf b2 = szeVar.c.b(szeVar.g);
                    yaf m = zaf.m(b2.d());
                    m.c();
                    zaf.v((zaf) m.b, b);
                    m.c();
                    zaf.w((zaf) m.b, i2);
                    b2.e((zaf) m.a());
                    szeVar.a.a((mbf) b2.a(), 232);
                    szeVar.i = false;
                    break;
                default:
                    rg8 rg8Var = new rg8(11);
                    rg8Var.b = Integer.valueOf(i2);
                    jm2 jm2Var = (jm2) mueVar.b;
                    if (((fed) jm2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    rg8Var.c = Boolean.valueOf(z);
                    jm2.K(jm2Var, new kpf(rg8Var));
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
