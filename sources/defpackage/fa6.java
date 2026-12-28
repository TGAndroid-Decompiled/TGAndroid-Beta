package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class fa6 extends v96 {
    public qc4 a;
    public u96 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final p8b h;

    public fa6(da6 da6Var) {
        new AtomicReference(null);
        this.a = new qc4();
        u96 u96Var = u96.b;
        this.b = u96Var;
        this.g = new ArrayList();
        this.c = new WeakReference(da6Var);
        this.h = new p8b(u96Var);
    }

    @Override
    public final void a(ca6 ca6Var) {
        aa6 se3Var;
        Object obj;
        da6 da6Var;
        t96 t96Var;
        d("addObserver");
        u96 u96Var = this.b;
        u96 u96Var2 = u96.a;
        if (u96Var != u96Var2) {
            u96Var2 = u96.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = ga6.a;
        boolean z = ca6Var instanceof aa6;
        boolean z2 = ca6Var instanceof d14;
        boolean z3 = false;
        if (z && z2) {
            se3Var = new se3((d14) ca6Var, (aa6) ca6Var, (byte) 0);
        } else if (z2) {
            se3Var = new se3((d14) ca6Var, null, (byte) 0);
        } else if (z) {
            se3Var = (aa6) ca6Var;
        } else {
            Class<?> cls = ca6Var.getClass();
            if (ga6.b(cls) == 2) {
                Object obj3 = ga6.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    xz4[] xz4VarArr = new xz4[size];
                    if (size <= 0) {
                        se3Var = new he9(xz4VarArr, (byte) 1);
                    } else {
                        ga6.a((Constructor) list.get(0), ca6Var);
                        throw null;
                    }
                } else {
                    ga6.a((Constructor) list.get(0), ca6Var);
                    throw null;
                }
            } else {
                se3Var = new se3(ca6Var);
            }
        }
        obj2.b = se3Var;
        obj2.a = u96Var2;
        qc4 qc4Var = this.a;
        o0a c = qc4Var.c(ca6Var);
        if (c != null) {
            obj = c.b;
        } else {
            HashMap hashMap2 = qc4Var.e;
            o0a o0aVar = new o0a(ca6Var, obj2);
            qc4Var.d++;
            o0a o0aVar2 = qc4Var.b;
            if (o0aVar2 == null) {
                qc4Var.a = o0aVar;
                qc4Var.b = o0aVar;
            } else {
                o0aVar2.c = o0aVar;
                o0aVar.d = o0aVar2;
                qc4Var.b = o0aVar;
            }
            hashMap2.put(ca6Var, o0aVar);
            obj = null;
        }
        if (((ea6) obj) != null || (da6Var = (da6) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        u96 c2 = c(ca6Var);
        this.d++;
        while (obj2.a.compareTo(c2) < 0 && this.a.e.containsKey(ca6Var)) {
            u96 u96Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(u96Var3);
            r96 r96Var = t96.Companion;
            u96 u96Var4 = obj2.a;
            r96Var.getClass();
            u96Var4.getClass();
            int ordinal = u96Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        t96Var = null;
                    } else {
                        t96Var = t96.ON_RESUME;
                    }
                } else {
                    t96Var = t96.ON_START;
                }
            } else {
                t96Var = t96.ON_CREATE;
            }
            if (t96Var != null) {
                obj2.a(da6Var, t96Var);
                arrayList.remove(arrayList.size() - 1);
                c2 = c(ca6Var);
            } else {
                ua5.o(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(ca6 ca6Var) {
        ca6Var.getClass();
        d("removeObserver");
        this.a.g(ca6Var);
    }

    public final u96 c(ca6 ca6Var) {
        o0a o0aVar;
        u96 u96Var;
        HashMap hashMap = this.a.e;
        u96 u96Var2 = null;
        if (hashMap.containsKey(ca6Var)) {
            o0aVar = ((o0a) hashMap.get(ca6Var)).d;
        } else {
            o0aVar = null;
        }
        if (o0aVar != null) {
            u96Var = ((ea6) o0aVar.b).a;
        } else {
            u96Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            u96Var2 = (u96) h50.g(1, arrayList);
        }
        u96 u96Var3 = this.b;
        if (u96Var == null || u96Var.compareTo(u96Var3) >= 0) {
            u96Var = u96Var3;
        }
        if (u96Var2 != null && u96Var2.compareTo(u96Var) < 0) {
            return u96Var2;
        }
        return u96Var;
    }

    public final void d(String str) {
        jt.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(ss6.o("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(t96 t96Var) {
        t96Var.getClass();
        d("handleLifecycleEvent");
        f(t96Var.a());
    }

    public final void f(u96 u96Var) {
        u96 u96Var2 = this.b;
        if (u96Var2 != u96Var) {
            u96 u96Var3 = u96.b;
            u96 u96Var4 = u96.a;
            if (u96Var2 == u96Var3 && u96Var == u96Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(u96Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = u96Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == u96Var4) {
                    this.a = new qc4();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fa6.g():void");
    }
}
