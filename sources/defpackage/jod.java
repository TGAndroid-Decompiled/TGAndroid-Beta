package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class jod {
    public static final oh6 i = new oh6("SessionTransController", null);
    public final zd1 a;
    public zea f;
    public ha1 g;
    public ffa h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final vd9 c = new vd9(Looper.getMainLooper(), (byte) 3);
    public final vnd d = new vnd(this, (byte) 0);

    public jod(zd1 zd1Var) {
        this.a = zd1Var;
    }

    public final pe9 a() {
        zea zeaVar = this.f;
        oh6 oh6Var = i;
        if (zeaVar == null) {
            oh6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        ae1 c = zeaVar.c();
        if (c == null) {
            oh6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        x1f.e("Must be called from the main thread.");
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
            ixe ixeVar = (ixe) it.next();
            byte b = this.e;
            switch (ixeVar.a) {
                case 0:
                    o2f.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    o2f o2fVar = (o2f) ixeVar.b;
                    o2fVar.c();
                    fef b2 = o2fVar.c.b(o2fVar.g);
                    udf m = vdf.m(b2.d());
                    m.c();
                    vdf.v((vdf) m.b, b);
                    m.c();
                    vdf.w((vdf) m.b, i2);
                    b2.e((vdf) m.a());
                    o2fVar.a.a((hef) b2.a(), 232);
                    o2fVar.i = false;
                    break;
                default:
                    fj8 fj8Var = new fj8(11);
                    fj8Var.b = Integer.valueOf(i2);
                    dn2 dn2Var = (dn2) ixeVar.b;
                    if (((bhd) dn2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    fj8Var.c = Boolean.valueOf(z);
                    dn2.L(dn2Var, new fsf(fj8Var));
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
