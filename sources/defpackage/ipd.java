package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class ipd {
    public static final ii6 i = new ii6("SessionTransController", null);
    public final le1 a;
    public nfa f;
    public ta1 g;
    public tfa h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final ke9 c = new ke9(Looper.getMainLooper(), (byte) 3);
    public final uod d = new uod(this, (byte) 0);

    public ipd(le1 le1Var) {
        this.a = le1Var;
    }

    public final ef9 a() {
        nfa nfaVar = this.f;
        ii6 ii6Var = i;
        if (nfaVar == null) {
            ii6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        me1 c = nfaVar.c();
        if (c == null) {
            ii6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        u2f.e("Must be called from the main thread.");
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
            fye fyeVar = (fye) it.next();
            byte b = this.e;
            switch (fyeVar.a) {
                case 0:
                    l3f.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    l3f l3fVar = (l3f) fyeVar.b;
                    l3fVar.c();
                    eff b2 = l3fVar.c.b(l3fVar.g);
                    tef m = uef.m(b2.d());
                    m.c();
                    uef.v((uef) m.b, b);
                    m.c();
                    uef.w((uef) m.b, i2);
                    b2.e((uef) m.a());
                    l3fVar.a.a((gff) b2.a(), 232);
                    l3fVar.i = false;
                    break;
                default:
                    uj8 uj8Var = new uj8(11);
                    uj8Var.b = Integer.valueOf(i2);
                    rn2 rn2Var = (rn2) fyeVar.b;
                    if (((zhd) rn2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    uj8Var.c = Boolean.valueOf(z);
                    rn2.L(rn2Var, new etf(uj8Var));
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
