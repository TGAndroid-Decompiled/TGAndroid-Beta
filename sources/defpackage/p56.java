package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class p56 extends f56 {
    public j94 a;
    public e56 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final e4b h;

    public p56(n56 n56Var) {
        new AtomicReference(null);
        this.a = new j94();
        e56 e56Var = e56.b;
        this.b = e56Var;
        this.g = new ArrayList();
        this.c = new WeakReference(n56Var);
        this.h = new e4b(e56Var);
    }

    @Override
    public final void a(m56 m56Var) {
        k56 nc3Var;
        Object obj;
        n56 n56Var;
        d56 d56Var;
        d("addObserver");
        e56 e56Var = this.b;
        e56 e56Var2 = e56.a;
        if (e56Var != e56Var2) {
            e56Var2 = e56.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = q56.a;
        boolean z = m56Var instanceof k56;
        boolean z2 = m56Var instanceof tx3;
        boolean z3 = false;
        if (z && z2) {
            nc3Var = new nc3((tx3) m56Var, (k56) m56Var, (byte) 0);
        } else if (z2) {
            nc3Var = new nc3((tx3) m56Var, null, (byte) 0);
        } else if (z) {
            nc3Var = (k56) m56Var;
        } else {
            Class<?> cls = m56Var.getClass();
            if (q56.b(cls) == 2) {
                Object obj3 = q56.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    xv4[] xv4VarArr = new xv4[size];
                    if (size <= 0) {
                        nc3Var = new n99(xv4VarArr, (byte) 1);
                    } else {
                        q56.a((Constructor) list.get(0), m56Var);
                        throw null;
                    }
                } else {
                    q56.a((Constructor) list.get(0), m56Var);
                    throw null;
                }
            } else {
                nc3Var = new nc3(m56Var);
            }
        }
        obj2.b = nc3Var;
        obj2.a = e56Var2;
        j94 j94Var = this.a;
        cw9 h = j94Var.h(m56Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = j94Var.e;
            cw9 cw9Var = new cw9(m56Var, obj2);
            j94Var.d++;
            cw9 cw9Var2 = j94Var.b;
            if (cw9Var2 == null) {
                j94Var.a = cw9Var;
                j94Var.b = cw9Var;
            } else {
                cw9Var2.c = cw9Var;
                cw9Var.d = cw9Var2;
                j94Var.b = cw9Var;
            }
            hashMap2.put(m56Var, cw9Var);
            obj = null;
        }
        if (((o56) obj) != null || (n56Var = (n56) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        e56 c = c(m56Var);
        this.d++;
        while (obj2.a.compareTo(c) < 0 && this.a.e.containsKey(m56Var)) {
            e56 e56Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(e56Var3);
            b56 b56Var = d56.Companion;
            e56 e56Var4 = obj2.a;
            b56Var.getClass();
            e56Var4.getClass();
            int ordinal = e56Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        d56Var = null;
                    } else {
                        d56Var = d56.ON_RESUME;
                    }
                } else {
                    d56Var = d56.ON_START;
                }
            } else {
                d56Var = d56.ON_CREATE;
            }
            if (d56Var != null) {
                obj2.a(n56Var, d56Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(m56Var);
            } else {
                d85.n(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(m56 m56Var) {
        m56Var.getClass();
        d("removeObserver");
        this.a.i(m56Var);
    }

    public final e56 c(m56 m56Var) {
        cw9 cw9Var;
        e56 e56Var;
        HashMap hashMap = this.a.e;
        e56 e56Var2 = null;
        if (hashMap.containsKey(m56Var)) {
            cw9Var = ((cw9) hashMap.get(m56Var)).d;
        } else {
            cw9Var = null;
        }
        if (cw9Var != null) {
            e56Var = ((o56) cw9Var.b).a;
        } else {
            e56Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            e56Var2 = (e56) b00.g(1, arrayList);
        }
        e56 e56Var3 = this.b;
        if (e56Var == null || e56Var.compareTo(e56Var3) >= 0) {
            e56Var = e56Var3;
        }
        if (e56Var2 != null && e56Var2.compareTo(e56Var) < 0) {
            return e56Var2;
        }
        return e56Var;
    }

    public final void d(String str) {
        xr.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(uv6.o("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(d56 d56Var) {
        d56Var.getClass();
        d("handleLifecycleEvent");
        f(d56Var.a());
    }

    public final void f(e56 e56Var) {
        e56 e56Var2 = this.b;
        if (e56Var2 != e56Var) {
            e56 e56Var3 = e56.b;
            e56 e56Var4 = e56.a;
            if (e56Var2 == e56Var3 && e56Var == e56Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(e56Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = e56Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == e56Var4) {
                    this.a = new j94();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p56.g():void");
    }
}
