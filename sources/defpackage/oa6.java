package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class oa6 extends ea6 {
    public tb4 a;
    public da6 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final ccb h;

    public oa6(ma6 ma6Var) {
        new AtomicReference(null);
        this.a = new tb4();
        da6 da6Var = da6.b;
        this.b = da6Var;
        this.g = new ArrayList();
        this.c = new WeakReference(ma6Var);
        this.h = new ccb(da6Var);
    }

    @Override
    public final void a(la6 la6Var) {
        ja6 se3Var;
        Object obj;
        ma6 ma6Var;
        ca6 ca6Var;
        d("addObserver");
        da6 da6Var = this.b;
        da6 da6Var2 = da6.a;
        if (da6Var != da6Var2) {
            da6Var2 = da6.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = pa6.a;
        boolean z = la6Var instanceof ja6;
        boolean z2 = la6Var instanceof j04;
        boolean z3 = false;
        if (z && z2) {
            se3Var = new se3((j04) la6Var, (ja6) la6Var, (byte) 0);
        } else if (z2) {
            se3Var = new se3((j04) la6Var, null, (byte) 0);
        } else if (z) {
            se3Var = (ja6) la6Var;
        } else {
            Class<?> cls = la6Var.getClass();
            if (pa6.b(cls) == 2) {
                Object obj3 = pa6.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    cz4[] cz4VarArr = new cz4[size];
                    if (size <= 0) {
                        se3Var = new xg9(cz4VarArr, (byte) 1);
                    } else {
                        pa6.a((Constructor) list.get(0), la6Var);
                        throw null;
                    }
                } else {
                    pa6.a((Constructor) list.get(0), la6Var);
                    throw null;
                }
            } else {
                se3Var = new se3(la6Var);
            }
        }
        obj2.b = se3Var;
        obj2.a = da6Var2;
        tb4 tb4Var = this.a;
        e3a c = tb4Var.c(la6Var);
        if (c != null) {
            obj = c.b;
        } else {
            HashMap hashMap2 = tb4Var.e;
            e3a e3aVar = new e3a(la6Var, obj2);
            tb4Var.d++;
            e3a e3aVar2 = tb4Var.b;
            if (e3aVar2 == null) {
                tb4Var.a = e3aVar;
                tb4Var.b = e3aVar;
            } else {
                e3aVar2.c = e3aVar;
                e3aVar.d = e3aVar2;
                tb4Var.b = e3aVar;
            }
            hashMap2.put(la6Var, e3aVar);
            obj = null;
        }
        if (((na6) obj) != null || (ma6Var = (ma6) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        da6 c2 = c(la6Var);
        this.d++;
        while (obj2.a.compareTo(c2) < 0 && this.a.e.containsKey(la6Var)) {
            da6 da6Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(da6Var3);
            aa6 aa6Var = ca6.Companion;
            da6 da6Var4 = obj2.a;
            aa6Var.getClass();
            da6Var4.getClass();
            int ordinal = da6Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        ca6Var = null;
                    } else {
                        ca6Var = ca6.ON_RESUME;
                    }
                } else {
                    ca6Var = ca6.ON_START;
                }
            } else {
                ca6Var = ca6.ON_CREATE;
            }
            if (ca6Var != null) {
                obj2.a(ma6Var, ca6Var);
                arrayList.remove(arrayList.size() - 1);
                c2 = c(la6Var);
            } else {
                ad5.o(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(la6 la6Var) {
        la6Var.getClass();
        d("removeObserver");
        this.a.i(la6Var);
    }

    public final da6 c(la6 la6Var) {
        e3a e3aVar;
        da6 da6Var;
        HashMap hashMap = this.a.e;
        da6 da6Var2 = null;
        if (hashMap.containsKey(la6Var)) {
            e3aVar = ((e3a) hashMap.get(la6Var)).d;
        } else {
            e3aVar = null;
        }
        if (e3aVar != null) {
            da6Var = ((na6) e3aVar.b).a;
        } else {
            da6Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            da6Var2 = (da6) o40.h(1, arrayList);
        }
        da6 da6Var3 = this.b;
        if (da6Var == null || da6Var.compareTo(da6Var3) >= 0) {
            da6Var = da6Var3;
        }
        if (da6Var2 != null && da6Var2.compareTo(da6Var) < 0) {
            return da6Var2;
        }
        return da6Var;
    }

    public final void d(String str) {
        ws.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(ho4.x("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(ca6 ca6Var) {
        ca6Var.getClass();
        d("handleLifecycleEvent");
        f(ca6Var.a());
    }

    public final void f(da6 da6Var) {
        da6 da6Var2 = this.b;
        if (da6Var2 != da6Var) {
            da6 da6Var3 = da6.b;
            da6 da6Var4 = da6.a;
            if (da6Var2 == da6Var3 && da6Var == da6Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(da6Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = da6Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == da6Var4) {
                    this.a = new tb4();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa6.g():void");
    }
}
