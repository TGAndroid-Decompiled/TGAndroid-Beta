package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class h76 extends x66 {
    public za4 a;
    public w66 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final c6b h;

    public h76(f76 f76Var) {
        new AtomicReference(null);
        this.a = new za4();
        w66 w66Var = w66.b;
        this.b = w66Var;
        this.g = new ArrayList();
        this.c = new WeakReference(f76Var);
        this.h = new c6b(w66Var);
    }

    @Override
    public final void a(e76 e76Var) {
        c76 ae3Var;
        Object obj;
        f76 f76Var;
        v66 v66Var;
        d("addObserver");
        w66 w66Var = this.b;
        w66 w66Var2 = w66.a;
        if (w66Var != w66Var2) {
            w66Var2 = w66.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = i76.a;
        boolean z = e76Var instanceof c76;
        boolean z2 = e76Var instanceof kz3;
        boolean z3 = false;
        if (z && z2) {
            ae3Var = new ae3((kz3) e76Var, (c76) e76Var, (byte) 0);
        } else if (z2) {
            ae3Var = new ae3((kz3) e76Var, null, (byte) 0);
        } else if (z) {
            ae3Var = (c76) e76Var;
        } else {
            Class<?> cls = e76Var.getClass();
            if (i76.b(cls) == 2) {
                Object obj3 = i76.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    ox4[] ox4VarArr = new ox4[size];
                    if (size <= 0) {
                        ae3Var = new ib9(ox4VarArr, (byte) 1);
                    } else {
                        i76.a((Constructor) list.get(0), e76Var);
                        throw null;
                    }
                } else {
                    i76.a((Constructor) list.get(0), e76Var);
                    throw null;
                }
            } else {
                ae3Var = new ae3(e76Var);
            }
        }
        obj2.b = ae3Var;
        obj2.a = w66Var2;
        za4 za4Var = this.a;
        vx9 h = za4Var.h(e76Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = za4Var.e;
            vx9 vx9Var = new vx9(e76Var, obj2);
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
            hashMap2.put(e76Var, vx9Var);
            obj = null;
        }
        if (((g76) obj) != null || (f76Var = (f76) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        w66 c = c(e76Var);
        this.d++;
        while (obj2.a.compareTo(c) < 0 && this.a.e.containsKey(e76Var)) {
            w66 w66Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(w66Var3);
            t66 t66Var = v66.Companion;
            w66 w66Var4 = obj2.a;
            t66Var.getClass();
            w66Var4.getClass();
            int ordinal = w66Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        v66Var = null;
                    } else {
                        v66Var = v66.ON_RESUME;
                    }
                } else {
                    v66Var = v66.ON_START;
                }
            } else {
                v66Var = v66.ON_CREATE;
            }
            if (v66Var != null) {
                obj2.a(f76Var, v66Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(e76Var);
            } else {
                v95.o(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(e76 e76Var) {
        e76Var.getClass();
        d("removeObserver");
        this.a.i(e76Var);
    }

    public final w66 c(e76 e76Var) {
        vx9 vx9Var;
        w66 w66Var;
        HashMap hashMap = this.a.e;
        w66 w66Var2 = null;
        if (hashMap.containsKey(e76Var)) {
            vx9Var = ((vx9) hashMap.get(e76Var)).d;
        } else {
            vx9Var = null;
        }
        if (vx9Var != null) {
            w66Var = ((g76) vx9Var.b).a;
        } else {
            w66Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            w66Var2 = (w66) z00.g(1, arrayList);
        }
        w66 w66Var3 = this.b;
        if (w66Var == null || w66Var.compareTo(w66Var3) >= 0) {
            w66Var = w66Var3;
        }
        if (w66Var2 != null && w66Var2.compareTo(w66Var) < 0) {
            return w66Var2;
        }
        return w66Var;
    }

    public final void d(String str) {
        js.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(jg4.y("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(v66 v66Var) {
        v66Var.getClass();
        d("handleLifecycleEvent");
        f(v66Var.a());
    }

    public final void f(w66 w66Var) {
        w66 w66Var2 = this.b;
        if (w66Var2 != w66Var) {
            w66 w66Var3 = w66.b;
            w66 w66Var4 = w66.a;
            if (w66Var2 == w66Var3 && w66Var == w66Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(w66Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = w66Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == w66Var4) {
                    this.a = new za4();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h76.g():void");
    }
}
