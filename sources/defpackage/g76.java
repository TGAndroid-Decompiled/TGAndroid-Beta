package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class g76 extends w66 {
    public ya4 a;
    public v66 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final b6b h;

    public g76(e76 e76Var) {
        new AtomicReference(null);
        this.a = new ya4();
        v66 v66Var = v66.b;
        this.b = v66Var;
        this.g = new ArrayList();
        this.c = new WeakReference(e76Var);
        this.h = new b6b(v66Var);
    }

    @Override
    public final void a(d76 d76Var) {
        b76 ae3Var;
        Object obj;
        e76 e76Var;
        u66 u66Var;
        d("addObserver");
        v66 v66Var = this.b;
        v66 v66Var2 = v66.a;
        if (v66Var != v66Var2) {
            v66Var2 = v66.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = h76.a;
        boolean z = d76Var instanceof b76;
        boolean z2 = d76Var instanceof kz3;
        boolean z3 = false;
        if (z && z2) {
            ae3Var = new ae3((kz3) d76Var, (b76) d76Var, (byte) 0);
        } else if (z2) {
            ae3Var = new ae3((kz3) d76Var, null, (byte) 0);
        } else if (z) {
            ae3Var = (b76) d76Var;
        } else {
            Class<?> cls = d76Var.getClass();
            if (h76.b(cls) == 2) {
                Object obj3 = h76.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    nx4[] nx4VarArr = new nx4[size];
                    if (size <= 0) {
                        ae3Var = new hb9(nx4VarArr, (byte) 1);
                    } else {
                        h76.a((Constructor) list.get(0), d76Var);
                        throw null;
                    }
                } else {
                    h76.a((Constructor) list.get(0), d76Var);
                    throw null;
                }
            } else {
                ae3Var = new ae3(d76Var);
            }
        }
        obj2.b = ae3Var;
        obj2.a = v66Var2;
        ya4 ya4Var = this.a;
        ux9 h = ya4Var.h(d76Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = ya4Var.e;
            ux9 ux9Var = new ux9(d76Var, obj2);
            ya4Var.d++;
            ux9 ux9Var2 = ya4Var.b;
            if (ux9Var2 == null) {
                ya4Var.a = ux9Var;
                ya4Var.b = ux9Var;
            } else {
                ux9Var2.c = ux9Var;
                ux9Var.d = ux9Var2;
                ya4Var.b = ux9Var;
            }
            hashMap2.put(d76Var, ux9Var);
            obj = null;
        }
        if (((f76) obj) != null || (e76Var = (e76) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        v66 c = c(d76Var);
        this.d++;
        while (obj2.a.compareTo(c) < 0 && this.a.e.containsKey(d76Var)) {
            v66 v66Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(v66Var3);
            s66 s66Var = u66.Companion;
            v66 v66Var4 = obj2.a;
            s66Var.getClass();
            v66Var4.getClass();
            int ordinal = v66Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        u66Var = null;
                    } else {
                        u66Var = u66.ON_RESUME;
                    }
                } else {
                    u66Var = u66.ON_START;
                }
            } else {
                u66Var = u66.ON_CREATE;
            }
            if (u66Var != null) {
                obj2.a(e76Var, u66Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(d76Var);
            } else {
                u95.o(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(d76 d76Var) {
        d76Var.getClass();
        d("removeObserver");
        this.a.i(d76Var);
    }

    public final v66 c(d76 d76Var) {
        ux9 ux9Var;
        v66 v66Var;
        HashMap hashMap = this.a.e;
        v66 v66Var2 = null;
        if (hashMap.containsKey(d76Var)) {
            ux9Var = ((ux9) hashMap.get(d76Var)).d;
        } else {
            ux9Var = null;
        }
        if (ux9Var != null) {
            v66Var = ((f76) ux9Var.b).a;
        } else {
            v66Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            v66Var2 = (v66) z00.g(1, arrayList);
        }
        v66 v66Var3 = this.b;
        if (v66Var == null || v66Var.compareTo(v66Var3) >= 0) {
            v66Var = v66Var3;
        }
        if (v66Var2 != null && v66Var2.compareTo(v66Var) < 0) {
            return v66Var2;
        }
        return v66Var;
    }

    public final void d(String str) {
        js.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(ig4.y("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(u66 u66Var) {
        u66Var.getClass();
        d("handleLifecycleEvent");
        f(u66Var.a());
    }

    public final void f(v66 v66Var) {
        v66 v66Var2 = this.b;
        if (v66Var2 != v66Var) {
            v66 v66Var3 = v66.b;
            v66 v66Var4 = v66.a;
            if (v66Var2 == v66Var3 && v66Var == v66Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(v66Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = v66Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == v66Var4) {
                    this.a = new ya4();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g76.g():void");
    }
}
