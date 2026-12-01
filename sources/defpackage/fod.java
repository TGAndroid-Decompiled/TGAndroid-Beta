package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class fod {
    public static final oh6 i = new oh6("SessionTransController", null);
    public final zd1 a;
    public vea f;
    public ha1 g;
    public bfa h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final rd9 c = new rd9(Looper.getMainLooper(), (byte) 3);
    public final rnd d = new rnd(this, (byte) 0);

    public fod(zd1 zd1Var) {
        this.a = zd1Var;
    }

    public final le9 a() {
        vea veaVar = this.f;
        oh6 oh6Var = i;
        if (veaVar == null) {
            oh6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        ae1 c = veaVar.c();
        if (c == null) {
            oh6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        t1f.e("Must be called from the main thread.");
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
            exe exeVar = (exe) it.next();
            byte b = this.e;
            switch (exeVar.a) {
                case 0:
                    k2f.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    k2f k2fVar = (k2f) exeVar.b;
                    k2fVar.c();
                    bef b2 = k2fVar.c.b(k2fVar.g);
                    qdf m = rdf.m(b2.d());
                    m.c();
                    rdf.v((rdf) m.b, b);
                    m.c();
                    rdf.w((rdf) m.b, i2);
                    b2.e((rdf) m.a());
                    k2fVar.a.a((def) b2.a(), 232);
                    k2fVar.i = false;
                    break;
                default:
                    bj8 bj8Var = new bj8(11);
                    bj8Var.b = Integer.valueOf(i2);
                    dn2 dn2Var = (dn2) exeVar.b;
                    if (((xgd) dn2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bj8Var.c = Boolean.valueOf(z);
                    dn2.L(dn2Var, new bsf(bj8Var));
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
