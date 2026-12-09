package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class vrd {
    public static final ek6 i = new ek6("SessionTransController", null);
    public final we1 a;
    public bia f;
    public eb1 g;
    public hia h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final eh9 c = new eh9(Looper.getMainLooper(), (byte) 3);
    public final hrd d = new hrd(this, (byte) 0);

    public vrd(we1 we1Var) {
        this.a = we1Var;
    }

    public final yh9 a() {
        bia biaVar = this.f;
        ek6 ek6Var = i;
        if (biaVar == null) {
            ek6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        xe1 c = biaVar.c();
        if (c == null) {
            ek6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        o5f.e("Must be called from the main thread.");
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
            u0f u0fVar = (u0f) it.next();
            byte b = this.e;
            switch (u0fVar.a) {
                case 0:
                    a6f.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    a6f a6fVar = (a6f) u0fVar.b;
                    a6fVar.c();
                    thf b2 = a6fVar.c.b(a6fVar.g);
                    hhf m = ihf.m(b2.d());
                    m.c();
                    ihf.v((ihf) m.b, b);
                    m.c();
                    ihf.w((ihf) m.b, i2);
                    b2.e((ihf) m.a());
                    a6fVar.a.a((vhf) b2.a(), 232);
                    a6fVar.i = false;
                    break;
                default:
                    qm8 qm8Var = new qm8(11);
                    qm8Var.b = Integer.valueOf(i2);
                    ao2 ao2Var = (ao2) u0fVar.b;
                    if (((nkd) ao2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qm8Var.c = Boolean.valueOf(z);
                    ao2.L(ao2Var, new tvf(qm8Var));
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
