package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class jpd {
    public static final ji6 i = new ji6("SessionTransController", null);
    public final le1 a;
    public ofa f;
    public ta1 g;
    public ufa h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final le9 c = new le9(Looper.getMainLooper(), (byte) 3);
    public final vod d = new vod(this, (byte) 0);

    public jpd(le1 le1Var) {
        this.a = le1Var;
    }

    public final ff9 a() {
        ofa ofaVar = this.f;
        ji6 ji6Var = i;
        if (ofaVar == null) {
            ji6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        me1 c = ofaVar.c();
        if (c == null) {
            ji6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        v2f.e("Must be called from the main thread.");
        return c.j;
    }

    public final void b(int i2) {
        boolean z;
        ta1 ta1Var = this.g;
        if (ta1Var != null) {
            ta1Var.d = true;
            va1 va1Var = ta1Var.b;
            if (va1Var != null && va1Var.b.cancel(true)) {
                ta1Var.a = null;
                ta1Var.b = null;
                ta1Var.c = null;
            }
        }
        i.b("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.e), Integer.valueOf(i2));
        Iterator it = new HashSet(this.b).iterator();
        while (it.hasNext()) {
            gye gyeVar = (gye) it.next();
            byte b = this.e;
            switch (gyeVar.a) {
                case 0:
                    m3f.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    m3f m3fVar = (m3f) gyeVar.b;
                    m3fVar.c();
                    fff b2 = m3fVar.c.b(m3fVar.g);
                    uef m = vef.m(b2.d());
                    m.c();
                    vef.v((vef) m.b, b);
                    m.c();
                    vef.w((vef) m.b, i2);
                    b2.e((vef) m.a());
                    m3fVar.a.a((hff) b2.a(), 232);
                    m3fVar.i = false;
                    break;
                default:
                    vj8 vj8Var = new vj8(11);
                    vj8Var.b = Integer.valueOf(i2);
                    rn2 rn2Var = (rn2) gyeVar.b;
                    if (((aid) rn2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    vj8Var.c = Boolean.valueOf(z);
                    rn2.L(rn2Var, new ftf(vj8Var));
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
