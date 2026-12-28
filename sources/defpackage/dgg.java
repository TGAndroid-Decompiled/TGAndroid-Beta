package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class dgg {
    public static final el6 i = new el6("SessionTransController", null);
    public final bf1 a;
    public hia f;
    public jb1 g;
    public nia h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final gh9 c = new gh9(Looper.getMainLooper(), (byte) 3);
    public final ofg d = new ofg(this, (byte) 0);

    public dgg(bf1 bf1Var) {
        this.a = bf1Var;
    }

    public final ai9 a() {
        hia hiaVar = this.f;
        el6 el6Var = i;
        if (hiaVar == null) {
            el6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        cf1 c = hiaVar.c();
        if (c == null) {
            el6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        dvh.e("Must be called from the main thread.");
        return c.j;
    }

    public final void b(int i2) {
        boolean z;
        jb1 jb1Var = this.g;
        if (jb1Var != null) {
            jb1Var.d = true;
            lb1 lb1Var = jb1Var.b;
            if (lb1Var != null && lb1Var.b.cancel(true)) {
                jb1Var.a = null;
                jb1Var.b = null;
                jb1Var.c = null;
            }
        }
        i.b("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.e), Integer.valueOf(i2));
        Iterator it = new HashSet(this.b).iterator();
        while (it.hasNext()) {
            zoh zohVar = (zoh) it.next();
            byte b = this.e;
            switch (zohVar.a) {
                case 0:
                    fuh.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    fuh fuhVar = (fuh) zohVar.b;
                    fuhVar.c();
                    z5i b2 = fuhVar.c.b(fuhVar.g);
                    n5i m = o5i.m(b2.d());
                    m.c();
                    o5i.v((o5i) m.b, b);
                    m.c();
                    o5i.w((o5i) m.b, i2);
                    b2.e((o5i) m.a());
                    fuhVar.a.a((b6i) b2.a(), 232);
                    fuhVar.i = false;
                    break;
                default:
                    an8 an8Var = new an8(11);
                    an8Var.b = Integer.valueOf(i2);
                    un2 un2Var = (un2) zohVar.b;
                    if (((y8g) un2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    an8Var.c = Boolean.valueOf(z);
                    un2.O(un2Var, new xji(an8Var));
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
