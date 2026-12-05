package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class r76 extends h76 {
    public ya4 a;
    public g76 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final q7b h;

    public r76(p76 p76Var) {
        new AtomicReference(null);
        this.a = new ya4();
        g76 g76Var = g76.b;
        this.b = g76Var;
        this.g = new ArrayList();
        this.c = new WeakReference(p76Var);
        this.h = new q7b(g76Var);
    }

    @Override
    public final void a(o76 o76Var) {
        m76 ae3Var;
        Object obj;
        p76 p76Var;
        f76 f76Var;
        d("addObserver");
        g76 g76Var = this.b;
        g76 g76Var2 = g76.a;
        if (g76Var != g76Var2) {
            g76Var2 = g76.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = s76.a;
        boolean z = o76Var instanceof m76;
        boolean z2 = o76Var instanceof mz3;
        boolean z3 = false;
        if (z && z2) {
            ae3Var = new ae3((mz3) o76Var, (m76) o76Var, (byte) 0);
        } else if (z2) {
            ae3Var = new ae3((mz3) o76Var, null, (byte) 0);
        } else if (z) {
            ae3Var = (m76) o76Var;
        } else {
            Class<?> cls = o76Var.getClass();
            if (s76.b(cls) == 2) {
                Object obj3 = s76.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    xx4[] xx4VarArr = new xx4[size];
                    if (size <= 0) {
                        ae3Var = new qc9(xx4VarArr, (byte) 1);
                    } else {
                        s76.a((Constructor) list.get(0), o76Var);
                        throw null;
                    }
                } else {
                    s76.a((Constructor) list.get(0), o76Var);
                    throw null;
                }
            } else {
                ae3Var = new ae3(o76Var);
            }
        }
        obj2.b = ae3Var;
        obj2.a = g76Var2;
        ya4 ya4Var = this.a;
        cz9 h = ya4Var.h(o76Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = ya4Var.e;
            cz9 cz9Var = new cz9(o76Var, obj2);
            ya4Var.d++;
            cz9 cz9Var2 = ya4Var.b;
            if (cz9Var2 == null) {
                ya4Var.a = cz9Var;
                ya4Var.b = cz9Var;
            } else {
                cz9Var2.c = cz9Var;
                cz9Var.d = cz9Var2;
                ya4Var.b = cz9Var;
            }
            hashMap2.put(o76Var, cz9Var);
            obj = null;
        }
        if (((q76) obj) != null || (p76Var = (p76) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        g76 c = c(o76Var);
        this.d++;
        while (obj2.a.compareTo(c) < 0 && this.a.e.containsKey(o76Var)) {
            g76 g76Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(g76Var3);
            d76 d76Var = f76.Companion;
            g76 g76Var4 = obj2.a;
            d76Var.getClass();
            g76Var4.getClass();
            int ordinal = g76Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        f76Var = null;
                    } else {
                        f76Var = f76.ON_RESUME;
                    }
                } else {
                    f76Var = f76.ON_START;
                }
            } else {
                f76Var = f76.ON_CREATE;
            }
            if (f76Var != null) {
                obj2.a(p76Var, f76Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(o76Var);
            } else {
                ea5.p(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(o76 o76Var) {
        o76Var.getClass();
        d("removeObserver");
        this.a.i(o76Var);
    }

    public final g76 c(o76 o76Var) {
        cz9 cz9Var;
        g76 g76Var;
        HashMap hashMap = this.a.e;
        g76 g76Var2 = null;
        if (hashMap.containsKey(o76Var)) {
            cz9Var = ((cz9) hashMap.get(o76Var)).d;
        } else {
            cz9Var = null;
        }
        if (cz9Var != null) {
            g76Var = ((q76) cz9Var.b).a;
        } else {
            g76Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            g76Var2 = (g76) a10.g(1, arrayList);
        }
        g76 g76Var3 = this.b;
        if (g76Var == null || g76Var.compareTo(g76Var3) >= 0) {
            g76Var = g76Var3;
        }
        if (g76Var2 != null && g76Var2.compareTo(g76Var) < 0) {
            return g76Var2;
        }
        return g76Var;
    }

    public final void d(String str) {
        ks.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(wx6.o("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(f76 f76Var) {
        f76Var.getClass();
        d("handleLifecycleEvent");
        f(f76Var.a());
    }

    public final void f(g76 g76Var) {
        g76 g76Var2 = this.b;
        if (g76Var2 != g76Var) {
            g76 g76Var3 = g76.b;
            g76 g76Var4 = g76.a;
            if (g76Var2 == g76Var3 && g76Var == g76Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(g76Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = g76Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == g76Var4) {
                    this.a = new ya4();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r76.g():void");
    }
}
