package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class li0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final yq c = new yq(new CopyOnWriteArrayList(), 0, (Object) null, (byte) 10);
    public final mt3 d = new mt3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public zye f;
    public sl8 g;
    public fb3 h;

    public abstract boolean a(ww6 ww6Var);

    public final yq b(k37 k37Var) {
        return new yq((CopyOnWriteArrayList) this.c.d, 0, k37Var, (byte) 10);
    }

    public abstract px6 c(k37 k37Var, oh2 oh2Var, long j);

    public final void d(l37 l37Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(l37Var);
        if (!isEmpty && hashSet.isEmpty()) {
            e();
        }
    }

    public final void f(l37 l37Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(l37Var);
        if (isEmpty) {
            g();
        }
    }

    public zye h() {
        return null;
    }

    public abstract ww6 i();

    public boolean j() {
        return true;
    }

    public final void l(l37 l37Var, sl8 sl8Var, fb3 fb3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        a7i.f(z);
        this.g = sl8Var;
        this.h = fb3Var;
        zye zyeVar = this.f;
        this.a.add(l37Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(l37Var);
            fb3Var.getClass();
            m(fb3Var);
        } else if (zyeVar != null) {
            f(l37Var);
            l37Var.a(this, zyeVar);
        }
    }

    public abstract void m(l9f l9fVar);

    public final void n(zye zyeVar) {
        this.f = zyeVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((l37) obj).a(this, zyeVar);
        }
    }

    public void o(px6 px6Var) {
        gl5[] gl5VarArr;
        fl5[] fl5VarArr;
        hk5 hk5Var = (hk5) px6Var;
        hk5Var.b.e.remove(hk5Var);
        for (gl5 gl5Var : hk5Var.N) {
            if (gl5Var.X) {
                for (fl5 fl5Var : gl5Var.P) {
                    fl5Var.l();
                    jt3 jt3Var = fl5Var.h;
                    if (jt3Var != null) {
                        jt3Var.c(fl5Var.e);
                        fl5Var.h = null;
                        fl5Var.g = null;
                    }
                }
            }
            ek5 ek5Var = gl5Var.d;
            int m = ek5Var.s.m();
            oc3 oc3Var = ek5Var.g;
            Uri b = ek5Var.e[m].b();
            nc3 nc3Var = (nc3) oc3Var.d.get(b);
            if (nc3Var != null) {
                HashMap hashMap = nc3Var.b;
                a7i.q(hashMap.containsKey(b));
                mc3 mc3Var = (mc3) hashMap.get(b);
                mc3Var.getClass();
                mc3Var.x = false;
            }
            ek5Var.o = null;
            gl5Var.s.f0(gl5Var);
            gl5Var.L.removeCallbacksAndMessages(null);
            gl5Var.b0 = true;
            gl5Var.M.clear();
        }
        hk5Var.K = null;
    }

    public final void p(l37 l37Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(l37Var);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            q();
            return;
        }
        d(l37Var);
    }

    public abstract void q();

    public final void r(nt3 nt3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            lt3 lt3Var = (lt3) it.next();
            if (lt3Var.b == nt3Var) {
                copyOnWriteArrayList.remove(lt3Var);
            }
        }
    }

    public final void s(o37 o37Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            n37 n37Var = (n37) it.next();
            if (n37Var.b == o37Var) {
                copyOnWriteArrayList.remove(n37Var);
            }
        }
    }

    public abstract void t(ww6 ww6Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
