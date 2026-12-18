package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class a4e {
    public static final jq6 i = new jq6("SessionTransController", null);
    public final qf1 a;
    public gra f;
    public yb1 g;
    public mra h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final yo9 c = new yo9(Looper.getMainLooper(), (byte) 3);
    public final m3e d = new m3e(this, (byte) 0);

    public a4e(qf1 qf1Var) {
        this.a = qf1Var;
    }

    public final tp9 a() {
        gra graVar = this.f;
        jq6 jq6Var = i;
        if (graVar == null) {
            jq6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        rf1 c = graVar.c();
        if (c == null) {
            jq6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        mif.e("Must be called from the main thread.");
        return c.j;
    }

    public final void b(int i2) {
        boolean z;
        yb1 yb1Var = this.g;
        if (yb1Var != null) {
            yb1Var.d = true;
            ac1 ac1Var = yb1Var.b;
            if (ac1Var != null && ac1Var.b.cancel(true)) {
                yb1Var.a = null;
                yb1Var.b = null;
                yb1Var.c = null;
            }
        }
        i.b("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.e), Integer.valueOf(i2));
        Iterator it = new HashSet(this.b).iterator();
        while (it.hasNext()) {
            zcf zcfVar = (zcf) it.next();
            byte b = this.e;
            switch (zcfVar.a) {
                case 0:
                    fif.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    fif fifVar = (fif) zcfVar.b;
                    fifVar.c();
                    xtf b2 = fifVar.c.b(fifVar.g);
                    ltf m = mtf.m(b2.d());
                    m.c();
                    mtf.v((mtf) m.b, b);
                    m.c();
                    mtf.w((mtf) m.b, i2);
                    b2.e((mtf) m.a());
                    fifVar.a.a((ztf) b2.a(), 232);
                    fifVar.i = false;
                    break;
                default:
                    cu8 cu8Var = new cu8(11);
                    cu8Var.b = Integer.valueOf(i2);
                    pp2 pp2Var = (pp2) zcfVar.b;
                    if (((wwd) pp2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    cu8Var.c = Boolean.valueOf(z);
                    pp2.M(pp2Var, new x7g(cu8Var));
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
