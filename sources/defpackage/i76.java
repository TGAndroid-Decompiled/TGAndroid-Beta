package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class i76 extends y66 {
    public za4 a;
    public x66 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final c6b h;

    public i76(g76 g76Var) {
        new AtomicReference(null);
        this.a = new za4();
        x66 x66Var = x66.b;
        this.b = x66Var;
        this.g = new ArrayList();
        this.c = new WeakReference(g76Var);
        this.h = new c6b(x66Var);
    }

    @Override
    public final void a(f76 f76Var) {
        d76 be3Var;
        Object obj;
        g76 g76Var;
        w66 w66Var;
        d("addObserver");
        x66 x66Var = this.b;
        x66 x66Var2 = x66.a;
        if (x66Var != x66Var2) {
            x66Var2 = x66.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = j76.a;
        boolean z = f76Var instanceof d76;
        boolean z2 = f76Var instanceof lz3;
        boolean z3 = false;
        if (z && z2) {
            be3Var = new be3((lz3) f76Var, (d76) f76Var, (byte) 0);
        } else if (z2) {
            be3Var = new be3((lz3) f76Var, null, (byte) 0);
        } else if (z) {
            be3Var = (d76) f76Var;
        } else {
            Class<?> cls = f76Var.getClass();
            if (j76.b(cls) == 2) {
                Object obj3 = j76.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    px4[] px4VarArr = new px4[size];
                    if (size <= 0) {
                        be3Var = new ib9(px4VarArr, (byte) 1);
                    } else {
                        j76.a((Constructor) list.get(0), f76Var);
                        throw null;
                    }
                } else {
                    j76.a((Constructor) list.get(0), f76Var);
                    throw null;
                }
            } else {
                be3Var = new be3(f76Var);
            }
        }
        obj2.b = be3Var;
        obj2.a = x66Var2;
        za4 za4Var = this.a;
        vx9 h = za4Var.h(f76Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = za4Var.e;
            vx9 vx9Var = new vx9(f76Var, obj2);
            za4Var.d++;
            vx9 vx9Var2 = za4Var.b;
            if (vx9Var2 == null) {
                za4Var.a = vx9Var;
                za4Var.b = vx9Var;
            } else {
                vx9Var2.c = vx9Var;
                vx9Var.d = vx9Var2;
                za4Var.b = vx9Var;
            }
            hashMap2.put(f76Var, vx9Var);
            obj = null;
        }
        if (((h76) obj) != null || (g76Var = (g76) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        x66 c = c(f76Var);
        this.d++;
        while (obj2.a.compareTo(c) < 0 && this.a.e.containsKey(f76Var)) {
            x66 x66Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(x66Var3);
            u66 u66Var = w66.Companion;
            x66 x66Var4 = obj2.a;
            u66Var.getClass();
            x66Var4.getClass();
            int ordinal = x66Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        w66Var = null;
                    } else {
                        w66Var = w66.ON_RESUME;
                    }
                } else {
                    w66Var = w66.ON_START;
                }
            } else {
                w66Var = w66.ON_CREATE;
            }
            if (w66Var != null) {
                obj2.a(g76Var, w66Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(f76Var);
            } else {
                w95.p(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(f76 f76Var) {
        f76Var.getClass();
        d("removeObserver");
        this.a.i(f76Var);
    }

    public final x66 c(f76 f76Var) {
        vx9 vx9Var;
        x66 x66Var;
        HashMap hashMap = this.a.e;
        x66 x66Var2 = null;
        if (hashMap.containsKey(f76Var)) {
            vx9Var = ((vx9) hashMap.get(f76Var)).d;
        } else {
            vx9Var = null;
        }
        if (vx9Var != null) {
            x66Var = ((h76) vx9Var.b).a;
        } else {
            x66Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            x66Var2 = (x66) a10.g(1, arrayList);
        }
        x66 x66Var3 = this.b;
        if (x66Var == null || x66Var.compareTo(x66Var3) >= 0) {
            x66Var = x66Var3;
        }
        if (x66Var2 != null && x66Var2.compareTo(x66Var) < 0) {
            return x66Var2;
        }
        return x66Var;
    }

    public final void d(String str) {
        ks.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(en4.x("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(w66 w66Var) {
        w66Var.getClass();
        d("handleLifecycleEvent");
        f(w66Var.a());
    }

    public final void f(x66 x66Var) {
        x66 x66Var2 = this.b;
        if (x66Var2 != x66Var) {
            x66 x66Var3 = x66.b;
            x66 x66Var4 = x66.a;
            if (x66Var2 == x66Var3 && x66Var == x66Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(x66Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = x66Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == x66Var4) {
                    this.a = new za4();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i76.g():void");
    }
}
