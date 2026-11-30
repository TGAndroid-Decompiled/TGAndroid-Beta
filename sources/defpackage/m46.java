package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class m46 extends c46 {
    public h94 a;
    public b46 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final y2b h;

    public m46(k46 k46Var) {
        new AtomicReference(null);
        this.a = new h94();
        b46 b46Var = b46.b;
        this.b = b46Var;
        this.g = new ArrayList();
        this.c = new WeakReference(k46Var);
        this.h = new y2b(b46Var);
    }

    @Override
    public final void a(j46 j46Var) {
        h46 kc3Var;
        Object obj;
        k46 k46Var;
        a46 a46Var;
        d("addObserver");
        b46 b46Var = this.b;
        b46 b46Var2 = b46.a;
        if (b46Var != b46Var2) {
            b46Var2 = b46.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = n46.a;
        boolean z = j46Var instanceof h46;
        boolean z2 = j46Var instanceof qx3;
        boolean z3 = false;
        if (z && z2) {
            kc3Var = new kc3((qx3) j46Var, (h46) j46Var, (byte) 0);
        } else if (z2) {
            kc3Var = new kc3((qx3) j46Var, null, (byte) 0);
        } else if (z) {
            kc3Var = (h46) j46Var;
        } else {
            Class<?> cls = j46Var.getClass();
            if (n46.b(cls) == 2) {
                Object obj3 = n46.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    cv4[] cv4VarArr = new cv4[size];
                    if (size <= 0) {
                        kc3Var = new h89(cv4VarArr, (byte) 1);
                    } else {
                        n46.a((Constructor) list.get(0), j46Var);
                        throw null;
                    }
                } else {
                    n46.a((Constructor) list.get(0), j46Var);
                    throw null;
                }
            } else {
                kc3Var = new kc3(j46Var);
            }
        }
        obj2.b = kc3Var;
        obj2.a = b46Var2;
        h94 h94Var = this.a;
        uu9 h = h94Var.h(j46Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = h94Var.e;
            uu9 uu9Var = new uu9(j46Var, obj2);
            h94Var.d++;
            uu9 uu9Var2 = h94Var.b;
            if (uu9Var2 == null) {
                h94Var.a = uu9Var;
                h94Var.b = uu9Var;
            } else {
                uu9Var2.c = uu9Var;
                uu9Var.d = uu9Var2;
                h94Var.b = uu9Var;
            }
            hashMap2.put(j46Var, uu9Var);
            obj = null;
        }
        if (((l46) obj) != null || (k46Var = (k46) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        b46 c = c(j46Var);
        this.d++;
        while (obj2.a.compareTo(c) < 0 && this.a.e.containsKey(j46Var)) {
            b46 b46Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(b46Var3);
            y36 y36Var = a46.Companion;
            b46 b46Var4 = obj2.a;
            y36Var.getClass();
            b46Var4.getClass();
            int ordinal = b46Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        a46Var = null;
                    } else {
                        a46Var = a46.ON_RESUME;
                    }
                } else {
                    a46Var = a46.ON_START;
                }
            } else {
                a46Var = a46.ON_CREATE;
            }
            if (a46Var != null) {
                obj2.a(k46Var, a46Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(j46Var);
            } else {
                kr5.o(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(j46 j46Var) {
        j46Var.getClass();
        d("removeObserver");
        this.a.i(j46Var);
    }

    public final b46 c(j46 j46Var) {
        uu9 uu9Var;
        b46 b46Var;
        HashMap hashMap = this.a.e;
        b46 b46Var2 = null;
        if (hashMap.containsKey(j46Var)) {
            uu9Var = ((uu9) hashMap.get(j46Var)).d;
        } else {
            uu9Var = null;
        }
        if (uu9Var != null) {
            b46Var = ((l46) uu9Var.b).a;
        } else {
            b46Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            b46Var2 = (b46) b00.g(1, arrayList);
        }
        b46 b46Var3 = this.b;
        if (b46Var == null || b46Var.compareTo(b46Var3) >= 0) {
            b46Var = b46Var3;
        }
        if (b46Var2 != null && b46Var2.compareTo(b46Var) < 0) {
            return b46Var2;
        }
        return b46Var;
    }

    public final void d(String str) {
        xr.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(me4.y("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(a46 a46Var) {
        a46Var.getClass();
        d("handleLifecycleEvent");
        f(a46Var.a());
    }

    public final void f(b46 b46Var) {
        b46 b46Var2 = this.b;
        if (b46Var2 != b46Var) {
            b46 b46Var3 = b46.b;
            b46 b46Var4 = b46.a;
            if (b46Var2 == b46Var3 && b46Var == b46Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(b46Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = b46Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == b46Var4) {
                    this.a = new h94();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m46.g():void");
    }
}
