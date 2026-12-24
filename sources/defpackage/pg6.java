package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class pg6 extends fg6 {
    public ng4 a;
    public eg6 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final akb h;

    public pg6(ng6 ng6Var) {
        new AtomicReference(null);
        this.a = new ng4();
        eg6 eg6Var = eg6.b;
        this.b = eg6Var;
        this.g = new ArrayList();
        this.c = new WeakReference(ng6Var);
        this.h = new akb(eg6Var);
    }

    @Override
    public final void a(mg6 mg6Var) {
        kg6 vh3Var;
        Object obj;
        ng6 ng6Var;
        dg6 dg6Var;
        d("addObserver");
        eg6 eg6Var = this.b;
        eg6 eg6Var2 = eg6.a;
        if (eg6Var != eg6Var2) {
            eg6Var2 = eg6.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = qg6.a;
        boolean z = mg6Var instanceof kg6;
        boolean z2 = mg6Var instanceof l44;
        boolean z3 = false;
        if (z && z2) {
            vh3Var = new vh3((l44) mg6Var, (kg6) mg6Var, (byte) 0);
        } else if (z2) {
            vh3Var = new vh3((l44) mg6Var, null, (byte) 0);
        } else if (z) {
            vh3Var = (kg6) mg6Var;
        } else {
            Class<?> cls = mg6Var.getClass();
            if (qg6.b(cls) == 2) {
                Object obj3 = qg6.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    d45[] d45VarArr = new d45[size];
                    if (size <= 0) {
                        vh3Var = new rn9(d45VarArr, (byte) 1);
                    } else {
                        qg6.a((Constructor) list.get(0), mg6Var);
                        throw null;
                    }
                } else {
                    qg6.a((Constructor) list.get(0), mg6Var);
                    throw null;
                }
            } else {
                vh3Var = new vh3(mg6Var);
            }
        }
        obj2.b = vh3Var;
        obj2.a = eg6Var2;
        ng4 ng4Var = this.a;
        laa c = ng4Var.c(mg6Var);
        if (c != null) {
            obj = c.b;
        } else {
            HashMap hashMap2 = ng4Var.e;
            laa laaVar = new laa(mg6Var, obj2);
            ng4Var.d++;
            laa laaVar2 = ng4Var.b;
            if (laaVar2 == null) {
                ng4Var.a = laaVar;
                ng4Var.b = laaVar;
            } else {
                laaVar2.c = laaVar;
                laaVar.d = laaVar2;
                ng4Var.b = laaVar;
            }
            hashMap2.put(mg6Var, laaVar);
            obj = null;
        }
        if (((og6) obj) != null || (ng6Var = (ng6) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        eg6 c2 = c(mg6Var);
        this.d++;
        while (obj2.a.compareTo(c2) < 0 && this.a.e.containsKey(mg6Var)) {
            eg6 eg6Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(eg6Var3);
            bg6 bg6Var = dg6.Companion;
            eg6 eg6Var4 = obj2.a;
            bg6Var.getClass();
            eg6Var4.getClass();
            int ordinal = eg6Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        dg6Var = null;
                    } else {
                        dg6Var = dg6.ON_RESUME;
                    }
                } else {
                    dg6Var = dg6.ON_START;
                }
            } else {
                dg6Var = dg6.ON_CREATE;
            }
            if (dg6Var != null) {
                obj2.a(ng6Var, dg6Var);
                arrayList.remove(arrayList.size() - 1);
                c2 = c(mg6Var);
            } else {
                ff5.p(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(mg6 mg6Var) {
        mg6Var.getClass();
        d("removeObserver");
        this.a.g(mg6Var);
    }

    public final eg6 c(mg6 mg6Var) {
        laa laaVar;
        eg6 eg6Var;
        HashMap hashMap = this.a.e;
        eg6 eg6Var2 = null;
        if (hashMap.containsKey(mg6Var)) {
            laaVar = ((laa) hashMap.get(mg6Var)).d;
        } else {
            laaVar = null;
        }
        if (laaVar != null) {
            eg6Var = ((og6) laaVar.b).a;
        } else {
            eg6Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            eg6Var2 = (eg6) y50.g(1, arrayList);
        }
        eg6 eg6Var3 = this.b;
        if (eg6Var == null || eg6Var.compareTo(eg6Var3) >= 0) {
            eg6Var = eg6Var3;
        }
        if (eg6Var2 != null && eg6Var2.compareTo(eg6Var) < 0) {
            return eg6Var2;
        }
        return eg6Var;
    }

    public final void d(String str) {
        yt.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(yz6.m("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(dg6 dg6Var) {
        dg6Var.getClass();
        d("handleLifecycleEvent");
        f(dg6Var.a());
    }

    public final void f(eg6 eg6Var) {
        eg6 eg6Var2 = this.b;
        if (eg6Var2 != eg6Var) {
            eg6 eg6Var3 = eg6.b;
            eg6 eg6Var4 = eg6.a;
            if (eg6Var2 == eg6Var3 && eg6Var == eg6Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(eg6Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = eg6Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == eg6Var4) {
                    this.a = new ng4();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg6.g():void");
    }
}
