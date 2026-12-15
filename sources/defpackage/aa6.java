package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class aa6 extends q96 {
    public wb4 a;
    public p96 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final hab h;

    public aa6(y96 y96Var) {
        new AtomicReference(null);
        this.a = new wb4();
        p96 p96Var = p96.b;
        this.b = p96Var;
        this.g = new ArrayList();
        this.c = new WeakReference(y96Var);
        this.h = new hab(p96Var);
    }

    @Override
    public final void a(x96 x96Var) {
        v96 xe3Var;
        Object obj;
        y96 y96Var;
        o96 o96Var;
        d("addObserver");
        p96 p96Var = this.b;
        p96 p96Var2 = p96.a;
        if (p96Var != p96Var2) {
            p96Var2 = p96.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = ba6.a;
        boolean z = x96Var instanceof v96;
        boolean z2 = x96Var instanceof j04;
        boolean z3 = false;
        if (z && z2) {
            xe3Var = new xe3((j04) x96Var, (v96) x96Var, (byte) 0);
        } else if (z2) {
            xe3Var = new xe3((j04) x96Var, null, (byte) 0);
        } else if (z) {
            xe3Var = (v96) x96Var;
        } else {
            Class<?> cls = x96Var.getClass();
            if (ba6.b(cls) == 2) {
                Object obj3 = ba6.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    wy4[] wy4VarArr = new wy4[size];
                    if (size <= 0) {
                        xe3Var = new af9(wy4VarArr, (byte) 1);
                    } else {
                        ba6.a((Constructor) list.get(0), x96Var);
                        throw null;
                    }
                } else {
                    ba6.a((Constructor) list.get(0), x96Var);
                    throw null;
                }
            } else {
                xe3Var = new xe3(x96Var);
            }
        }
        obj2.b = xe3Var;
        obj2.a = p96Var2;
        wb4 wb4Var = this.a;
        j1a h = wb4Var.h(x96Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = wb4Var.e;
            j1a j1aVar = new j1a(x96Var, obj2);
            wb4Var.d++;
            j1a j1aVar2 = wb4Var.b;
            if (j1aVar2 == null) {
                wb4Var.a = j1aVar;
                wb4Var.b = j1aVar;
            } else {
                j1aVar2.c = j1aVar;
                j1aVar.d = j1aVar2;
                wb4Var.b = j1aVar;
            }
            hashMap2.put(x96Var, j1aVar);
            obj = null;
        }
        if (((z96) obj) != null || (y96Var = (y96) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        p96 c = c(x96Var);
        this.d++;
        while (obj2.a.compareTo(c) < 0 && this.a.e.containsKey(x96Var)) {
            p96 p96Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(p96Var3);
            m96 m96Var = o96.Companion;
            p96 p96Var4 = obj2.a;
            m96Var.getClass();
            p96Var4.getClass();
            int ordinal = p96Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        o96Var = null;
                    } else {
                        o96Var = o96.ON_RESUME;
                    }
                } else {
                    o96Var = o96.ON_START;
                }
            } else {
                o96Var = o96.ON_CREATE;
            }
            if (o96Var != null) {
                obj2.a(y96Var, o96Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(x96Var);
            } else {
                h95.q(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(x96 x96Var) {
        x96Var.getClass();
        d("removeObserver");
        this.a.i(x96Var);
    }

    public final p96 c(x96 x96Var) {
        j1a j1aVar;
        p96 p96Var;
        HashMap hashMap = this.a.e;
        p96 p96Var2 = null;
        if (hashMap.containsKey(x96Var)) {
            j1aVar = ((j1a) hashMap.get(x96Var)).d;
        } else {
            j1aVar = null;
        }
        if (j1aVar != null) {
            p96Var = ((z96) j1aVar.b).a;
        } else {
            p96Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            p96Var2 = (p96) o40.h(1, arrayList);
        }
        p96 p96Var3 = this.b;
        if (p96Var == null || p96Var.compareTo(p96Var3) >= 0) {
            p96Var = p96Var3;
        }
        if (p96Var2 != null && p96Var2.compareTo(p96Var) < 0) {
            return p96Var2;
        }
        return p96Var;
    }

    public final void d(String str) {
        ws.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(jo4.x("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(o96 o96Var) {
        o96Var.getClass();
        d("handleLifecycleEvent");
        f(o96Var.a());
    }

    public final void f(p96 p96Var) {
        p96 p96Var2 = this.b;
        if (p96Var2 != p96Var) {
            p96 p96Var3 = p96.b;
            p96 p96Var4 = p96.a;
            if (p96Var2 == p96Var3 && p96Var == p96Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(p96Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = p96Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == p96Var4) {
                    this.a = new wb4();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aa6.g():void");
    }
}
