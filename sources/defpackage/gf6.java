package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class gf6 extends we6 {
    public jf4 a;
    public ve6 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final cib h;

    public gf6(ef6 ef6Var) {
        new AtomicReference(null);
        this.a = new jf4();
        ve6 ve6Var = ve6.b;
        this.b = ve6Var;
        this.g = new ArrayList();
        this.c = new WeakReference(ef6Var);
        this.h = new cib(ve6Var);
    }

    @Override
    public final void a(df6 df6Var) {
        bf6 rg3Var;
        Object obj;
        ef6 ef6Var;
        ue6 ue6Var;
        d("addObserver");
        ve6 ve6Var = this.b;
        ve6 ve6Var2 = ve6.a;
        if (ve6Var != ve6Var2) {
            ve6Var2 = ve6.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = hf6.a;
        boolean z = df6Var instanceof bf6;
        boolean z2 = df6Var instanceof d34;
        boolean z3 = false;
        if (z && z2) {
            rg3Var = new rg3((d34) df6Var, (bf6) df6Var, (byte) 0);
        } else if (z2) {
            rg3Var = new rg3((d34) df6Var, null, (byte) 0);
        } else if (z) {
            rg3Var = (bf6) df6Var;
        } else {
            Class<?> cls = df6Var.getClass();
            if (hf6.b(cls) == 2) {
                Object obj3 = hf6.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    z25[] z25VarArr = new z25[size];
                    if (size <= 0) {
                        rg3Var = new xl9(z25VarArr, (byte) 1);
                    } else {
                        hf6.a((Constructor) list.get(0), df6Var);
                        throw null;
                    }
                } else {
                    hf6.a((Constructor) list.get(0), df6Var);
                    throw null;
                }
            } else {
                rg3Var = new rg3(df6Var);
            }
        }
        obj2.b = rg3Var;
        obj2.a = ve6Var2;
        jf4 jf4Var = this.a;
        x8a f = jf4Var.f(df6Var);
        if (f != null) {
            obj = f.b;
        } else {
            HashMap hashMap2 = jf4Var.e;
            x8a x8aVar = new x8a(df6Var, obj2);
            jf4Var.d++;
            x8a x8aVar2 = jf4Var.b;
            if (x8aVar2 == null) {
                jf4Var.a = x8aVar;
                jf4Var.b = x8aVar;
            } else {
                x8aVar2.c = x8aVar;
                x8aVar.d = x8aVar2;
                jf4Var.b = x8aVar;
            }
            hashMap2.put(df6Var, x8aVar);
            obj = null;
        }
        if (((ff6) obj) != null || (ef6Var = (ef6) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        ve6 c = c(df6Var);
        this.d++;
        while (obj2.a.compareTo(c) < 0 && this.a.e.containsKey(df6Var)) {
            ve6 ve6Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(ve6Var3);
            se6 se6Var = ue6.Companion;
            ve6 ve6Var4 = obj2.a;
            se6Var.getClass();
            ve6Var4.getClass();
            int ordinal = ve6Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        ue6Var = null;
                    } else {
                        ue6Var = ue6.ON_RESUME;
                    }
                } else {
                    ue6Var = ue6.ON_START;
                }
            } else {
                ue6Var = ue6.ON_CREATE;
            }
            if (ue6Var != null) {
                obj2.a(ef6Var, ue6Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(df6Var);
            } else {
                wd5.q(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(df6 df6Var) {
        df6Var.getClass();
        d("removeObserver");
        this.a.g(df6Var);
    }

    public final ve6 c(df6 df6Var) {
        x8a x8aVar;
        ve6 ve6Var;
        HashMap hashMap = this.a.e;
        ve6 ve6Var2 = null;
        if (hashMap.containsKey(df6Var)) {
            x8aVar = ((x8a) hashMap.get(df6Var)).d;
        } else {
            x8aVar = null;
        }
        if (x8aVar != null) {
            ve6Var = ((ff6) x8aVar.b).a;
        } else {
            ve6Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            ve6Var2 = (ve6) y40.g(1, arrayList);
        }
        ve6 ve6Var3 = this.b;
        if (ve6Var == null || ve6Var.compareTo(ve6Var3) >= 0) {
            ve6Var = ve6Var3;
        }
        if (ve6Var2 != null && ve6Var2.compareTo(ve6Var) < 0) {
            return ve6Var2;
        }
        return ve6Var;
    }

    public final void d(String str) {
        xs.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(ny6.m("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(ue6 ue6Var) {
        ue6Var.getClass();
        d("handleLifecycleEvent");
        f(ue6Var.a());
    }

    public final void f(ve6 ve6Var) {
        ve6 ve6Var2 = this.b;
        if (ve6Var2 != ve6Var) {
            ve6 ve6Var3 = ve6.b;
            ve6 ve6Var4 = ve6.a;
            if (ve6Var2 == ve6Var3 && ve6Var == ve6Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(ve6Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = ve6Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == ve6Var4) {
                    this.a = new jf4();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf6.g():void");
    }
}
