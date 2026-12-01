package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class n66 extends d66 {
    public fa4 a;
    public c66 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final i5b h;

    public n66(l66 l66Var) {
        new AtomicReference(null);
        this.a = new fa4();
        c66 c66Var = c66.b;
        this.b = c66Var;
        this.g = new ArrayList();
        this.c = new WeakReference(l66Var);
        this.h = new i5b(c66Var);
    }

    @Override
    public final void a(k66 k66Var) {
        i66 hd3Var;
        Object obj;
        l66 l66Var;
        b66 b66Var;
        d("addObserver");
        c66 c66Var = this.b;
        c66 c66Var2 = c66.a;
        if (c66Var != c66Var2) {
            c66Var2 = c66.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = o66.a;
        boolean z = k66Var instanceof i66;
        boolean z2 = k66Var instanceof ry3;
        boolean z3 = false;
        if (z && z2) {
            hd3Var = new hd3((ry3) k66Var, (i66) k66Var, (byte) 0);
        } else if (z2) {
            hd3Var = new hd3((ry3) k66Var, null, (byte) 0);
        } else if (z) {
            hd3Var = (i66) k66Var;
        } else {
            Class<?> cls = k66Var.getClass();
            if (o66.b(cls) == 2) {
                Object obj3 = o66.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    uw4[] uw4VarArr = new uw4[size];
                    if (size <= 0) {
                        hd3Var = new pa9(uw4VarArr, (byte) 1);
                    } else {
                        o66.a((Constructor) list.get(0), k66Var);
                        throw null;
                    }
                } else {
                    o66.a((Constructor) list.get(0), k66Var);
                    throw null;
                }
            } else {
                hd3Var = new hd3(k66Var);
            }
        }
        obj2.b = hd3Var;
        obj2.a = c66Var2;
        fa4 fa4Var = this.a;
        ex9 h = fa4Var.h(k66Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = fa4Var.e;
            ex9 ex9Var = new ex9(k66Var, obj2);
            fa4Var.d++;
            ex9 ex9Var2 = fa4Var.b;
            if (ex9Var2 == null) {
                fa4Var.a = ex9Var;
                fa4Var.b = ex9Var;
            } else {
                ex9Var2.c = ex9Var;
                ex9Var.d = ex9Var2;
                fa4Var.b = ex9Var;
            }
            hashMap2.put(k66Var, ex9Var);
            obj = null;
        }
        if (((m66) obj) != null || (l66Var = (l66) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        c66 c = c(k66Var);
        this.d++;
        while (obj2.a.compareTo(c) < 0 && this.a.e.containsKey(k66Var)) {
            c66 c66Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(c66Var3);
            z56 z56Var = b66.Companion;
            c66 c66Var4 = obj2.a;
            z56Var.getClass();
            c66Var4.getClass();
            int ordinal = c66Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        b66Var = null;
                    } else {
                        b66Var = b66.ON_RESUME;
                    }
                } else {
                    b66Var = b66.ON_START;
                }
            } else {
                b66Var = b66.ON_CREATE;
            }
            if (b66Var != null) {
                obj2.a(l66Var, b66Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(k66Var);
            } else {
                b95.n(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(k66 k66Var) {
        k66Var.getClass();
        d("removeObserver");
        this.a.i(k66Var);
    }

    public final c66 c(k66 k66Var) {
        ex9 ex9Var;
        c66 c66Var;
        HashMap hashMap = this.a.e;
        c66 c66Var2 = null;
        if (hashMap.containsKey(k66Var)) {
            ex9Var = ((ex9) hashMap.get(k66Var)).d;
        } else {
            ex9Var = null;
        }
        if (ex9Var != null) {
            c66Var = ((m66) ex9Var.b).a;
        } else {
            c66Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            c66Var2 = (c66) m00.g(1, arrayList);
        }
        c66 c66Var3 = this.b;
        if (c66Var == null || c66Var.compareTo(c66Var3) >= 0) {
            c66Var = c66Var3;
        }
        if (c66Var2 != null && c66Var2.compareTo(c66Var) < 0) {
            return c66Var2;
        }
        return c66Var;
    }

    public final void d(String str) {
        wr.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(sw6.o("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(b66 b66Var) {
        b66Var.getClass();
        d("handleLifecycleEvent");
        f(b66Var.a());
    }

    public final void f(c66 c66Var) {
        c66 c66Var2 = this.b;
        if (c66Var2 != c66Var) {
            c66 c66Var3 = c66.b;
            c66 c66Var4 = c66.a;
            if (c66Var2 == c66Var3 && c66Var == c66Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(c66Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = c66Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == c66Var4) {
                    this.a = new fa4();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n66.g():void");
    }
}
