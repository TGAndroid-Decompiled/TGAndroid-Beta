package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class g5e {
    public static final pr6 i = new pr6("SessionTransController", null);
    public final og1 a;
    public xra f;
    public vc1 g;
    public dsa h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final rp9 c = new rp9(Looper.getMainLooper(), (byte) 3);
    public final s4e d = new s4e(this, (byte) 0);

    public g5e(og1 og1Var) {
        this.a = og1Var;
    }

    public final lq9 a() {
        xra xraVar = this.f;
        pr6 pr6Var = i;
        if (xraVar == null) {
            pr6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        pg1 c = xraVar.c();
        if (c == null) {
            pr6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        rjf.e("Must be called from the main thread.");
        return c.j;
    }

    public final void b(int i2) {
        boolean z;
        vc1 vc1Var = this.g;
        if (vc1Var != null) {
            vc1Var.d = true;
            xc1 xc1Var = vc1Var.b;
            if (xc1Var != null && xc1Var.b.cancel(true)) {
                vc1Var.a = null;
                vc1Var.b = null;
                vc1Var.c = null;
            }
        }
        i.b("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.e), Integer.valueOf(i2));
        Iterator it = new HashSet(this.b).iterator();
        while (it.hasNext()) {
            def defVar = (def) it.next();
            byte b = this.e;
            switch (defVar.a) {
                case 0:
                    jjf.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    jjf jjfVar = (jjf) defVar.b;
                    jjfVar.c();
                    bvf b2 = jjfVar.c.b(jjfVar.g);
                    puf m = quf.m(b2.d());
                    m.c();
                    quf.v((quf) m.b, b);
                    m.c();
                    quf.w((quf) m.b, i2);
                    b2.e((quf) m.a());
                    jjfVar.a.a((dvf) b2.a(), 232);
                    jjfVar.i = false;
                    break;
                default:
                    ou8 ou8Var = new ou8(11);
                    ou8Var.b = Integer.valueOf(i2);
                    pq2 pq2Var = (pq2) defVar.b;
                    if (((byd) pq2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ou8Var.c = Boolean.valueOf(z);
                    pq2.L(pq2Var, new a9g(ou8Var));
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
