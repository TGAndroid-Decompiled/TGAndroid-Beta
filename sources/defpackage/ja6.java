package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class ja6 extends z96 {
    public rc4 a;
    public y96 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final iab h;

    public ja6(ha6 ha6Var) {
        new AtomicReference(null);
        this.a = new rc4();
        y96 y96Var = y96.b;
        this.b = y96Var;
        this.g = new ArrayList();
        this.c = new WeakReference(ha6Var);
        this.h = new iab(y96Var);
    }

    @Override
    public final void a(ga6 ga6Var) {
        ea6 te3Var;
        Object obj;
        ha6 ha6Var;
        x96 x96Var;
        d("addObserver");
        y96 y96Var = this.b;
        y96 y96Var2 = y96.a;
        if (y96Var != y96Var2) {
            y96Var2 = y96.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = ka6.a;
        boolean z = ga6Var instanceof ea6;
        boolean z2 = ga6Var instanceof e14;
        boolean z3 = false;
        if (z && z2) {
            te3Var = new te3((e14) ga6Var, (ea6) ga6Var, (byte) 0);
        } else if (z2) {
            te3Var = new te3((e14) ga6Var, null, (byte) 0);
        } else if (z) {
            te3Var = (ea6) ga6Var;
        } else {
            Class<?> cls = ga6Var.getClass();
            if (ka6.b(cls) == 2) {
                Object obj3 = ka6.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    yz4[] yz4VarArr = new yz4[size];
                    if (size <= 0) {
                        te3Var = new zf9(yz4VarArr, (byte) 1);
                    } else {
                        ka6.a((Constructor) list.get(0), ga6Var);
                        throw null;
                    }
                } else {
                    ka6.a((Constructor) list.get(0), ga6Var);
                    throw null;
                }
            } else {
                te3Var = new te3(ga6Var);
            }
        }
        obj2.b = te3Var;
        obj2.a = y96Var2;
        rc4 rc4Var = this.a;
        h2a c = rc4Var.c(ga6Var);
        if (c != null) {
            obj = c.b;
        } else {
            HashMap hashMap2 = rc4Var.e;
            h2a h2aVar = new h2a(ga6Var, obj2);
            rc4Var.d++;
            h2a h2aVar2 = rc4Var.b;
            if (h2aVar2 == null) {
                rc4Var.a = h2aVar;
                rc4Var.b = h2aVar;
            } else {
                h2aVar2.c = h2aVar;
                h2aVar.d = h2aVar2;
                rc4Var.b = h2aVar;
            }
            hashMap2.put(ga6Var, h2aVar);
            obj = null;
        }
        if (((ia6) obj) != null || (ha6Var = (ha6) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        y96 c2 = c(ga6Var);
        this.d++;
        while (obj2.a.compareTo(c2) < 0 && this.a.e.containsKey(ga6Var)) {
            y96 y96Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(y96Var3);
            v96 v96Var = x96.Companion;
            y96 y96Var4 = obj2.a;
            v96Var.getClass();
            y96Var4.getClass();
            int ordinal = y96Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        x96Var = null;
                    } else {
                        x96Var = x96.ON_RESUME;
                    }
                } else {
                    x96Var = x96.ON_START;
                }
            } else {
                x96Var = x96.ON_CREATE;
            }
            if (x96Var != null) {
                obj2.a(ha6Var, x96Var);
                arrayList.remove(arrayList.size() - 1);
                c2 = c(ga6Var);
            } else {
                wa5.p(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(ga6 ga6Var) {
        ga6Var.getClass();
        d("removeObserver");
        this.a.g(ga6Var);
    }

    public final y96 c(ga6 ga6Var) {
        h2a h2aVar;
        y96 y96Var;
        HashMap hashMap = this.a.e;
        y96 y96Var2 = null;
        if (hashMap.containsKey(ga6Var)) {
            h2aVar = ((h2a) hashMap.get(ga6Var)).d;
        } else {
            h2aVar = null;
        }
        if (h2aVar != null) {
            y96Var = ((ia6) h2aVar.b).a;
        } else {
            y96Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            y96Var2 = (y96) h50.g(1, arrayList);
        }
        y96 y96Var3 = this.b;
        if (y96Var == null || y96Var.compareTo(y96Var3) >= 0) {
            y96Var = y96Var3;
        }
        if (y96Var2 != null && y96Var2.compareTo(y96Var) < 0) {
            return y96Var2;
        }
        return y96Var;
    }

    public final void d(String str) {
        jt.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(zt6.o("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(x96 x96Var) {
        x96Var.getClass();
        d("handleLifecycleEvent");
        f(x96Var.a());
    }

    public final void f(y96 y96Var) {
        y96 y96Var2 = this.b;
        if (y96Var2 != y96Var) {
            y96 y96Var3 = y96.b;
            y96 y96Var4 = y96.a;
            if (y96Var2 == y96Var3 && y96Var == y96Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(y96Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = y96Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == y96Var4) {
                    this.a = new rc4();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ja6.g():void");
    }
}
