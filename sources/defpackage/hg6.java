package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class hg6 extends xf6 {
    public gg4 a;
    public wf6 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final tjb h;

    public hg6(fg6 fg6Var) {
        new AtomicReference(null);
        this.a = new gg4();
        wf6 wf6Var = wf6.b;
        this.b = wf6Var;
        this.g = new ArrayList();
        this.c = new WeakReference(fg6Var);
        this.h = new tjb(wf6Var);
    }

    @Override
    public final void a(eg6 eg6Var) {
        cg6 nh3Var;
        Object obj;
        fg6 fg6Var;
        vf6 vf6Var;
        d("addObserver");
        wf6 wf6Var = this.b;
        wf6 wf6Var2 = wf6.a;
        if (wf6Var != wf6Var2) {
            wf6Var2 = wf6.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = ig6.a;
        boolean z = eg6Var instanceof cg6;
        boolean z2 = eg6Var instanceof g44;
        boolean z3 = false;
        if (z && z2) {
            nh3Var = new nh3((g44) eg6Var, (cg6) eg6Var, (byte) 0);
        } else if (z2) {
            nh3Var = new nh3((g44) eg6Var, null, (byte) 0);
        } else if (z) {
            nh3Var = (cg6) eg6Var;
        } else {
            Class<?> cls = eg6Var.getClass();
            if (ig6.b(cls) == 2) {
                Object obj3 = ig6.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    y35[] y35VarArr = new y35[size];
                    if (size <= 0) {
                        nh3Var = new ln9(y35VarArr, (byte) 1);
                    } else {
                        ig6.a((Constructor) list.get(0), eg6Var);
                        throw null;
                    }
                } else {
                    ig6.a((Constructor) list.get(0), eg6Var);
                    throw null;
                }
            } else {
                nh3Var = new nh3(eg6Var);
            }
        }
        obj2.b = nh3Var;
        obj2.a = wf6Var2;
        gg4 gg4Var = this.a;
        daa c = gg4Var.c(eg6Var);
        if (c != null) {
            obj = c.b;
        } else {
            HashMap hashMap2 = gg4Var.e;
            daa daaVar = new daa(eg6Var, obj2);
            gg4Var.d++;
            daa daaVar2 = gg4Var.b;
            if (daaVar2 == null) {
                gg4Var.a = daaVar;
                gg4Var.b = daaVar;
            } else {
                daaVar2.c = daaVar;
                daaVar.d = daaVar2;
                gg4Var.b = daaVar;
            }
            hashMap2.put(eg6Var, daaVar);
            obj = null;
        }
        if (((gg6) obj) != null || (fg6Var = (fg6) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        wf6 c2 = c(eg6Var);
        this.d++;
        while (obj2.a.compareTo(c2) < 0 && this.a.e.containsKey(eg6Var)) {
            wf6 wf6Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(wf6Var3);
            tf6 tf6Var = vf6.Companion;
            wf6 wf6Var4 = obj2.a;
            tf6Var.getClass();
            wf6Var4.getClass();
            int ordinal = wf6Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        vf6Var = null;
                    } else {
                        vf6Var = vf6.ON_RESUME;
                    }
                } else {
                    vf6Var = vf6.ON_START;
                }
            } else {
                vf6Var = vf6.ON_CREATE;
            }
            if (vf6Var != null) {
                obj2.a(fg6Var, vf6Var);
                arrayList.remove(arrayList.size() - 1);
                c2 = c(eg6Var);
            } else {
                ye5.q(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(eg6 eg6Var) {
        eg6Var.getClass();
        d("removeObserver");
        this.a.g(eg6Var);
    }

    public final wf6 c(eg6 eg6Var) {
        daa daaVar;
        wf6 wf6Var;
        HashMap hashMap = this.a.e;
        wf6 wf6Var2 = null;
        if (hashMap.containsKey(eg6Var)) {
            daaVar = ((daa) hashMap.get(eg6Var)).d;
        } else {
            daaVar = null;
        }
        if (daaVar != null) {
            wf6Var = ((gg6) daaVar.b).a;
        } else {
            wf6Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            wf6Var2 = (wf6) w50.g(1, arrayList);
        }
        wf6 wf6Var3 = this.b;
        if (wf6Var == null || wf6Var.compareTo(wf6Var3) >= 0) {
            wf6Var = wf6Var3;
        }
        if (wf6Var2 != null && wf6Var2.compareTo(wf6Var) < 0) {
            return wf6Var2;
        }
        return wf6Var;
    }

    public final void d(String str) {
        wt.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(qz6.n("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(vf6 vf6Var) {
        vf6Var.getClass();
        d("handleLifecycleEvent");
        f(vf6Var.a());
    }

    public final void f(wf6 wf6Var) {
        wf6 wf6Var2 = this.b;
        if (wf6Var2 != wf6Var) {
            wf6 wf6Var3 = wf6.b;
            wf6 wf6Var4 = wf6.a;
            if (wf6Var2 == wf6Var3 && wf6Var == wf6Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(wf6Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = wf6Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == wf6Var4) {
                    this.a = new gg4();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg6.g():void");
    }
}
