package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class m66 extends c66 {
    public ea4 a;
    public b66 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final j5b h;

    public m66(k66 k66Var) {
        new AtomicReference(null);
        this.a = new ea4();
        b66 b66Var = b66.b;
        this.b = b66Var;
        this.g = new ArrayList();
        this.c = new WeakReference(k66Var);
        this.h = new j5b(b66Var);
    }

    @Override
    public final void a(j66 j66Var) {
        h66 hd3Var;
        Object obj;
        k66 k66Var;
        a66 a66Var;
        d("addObserver");
        b66 b66Var = this.b;
        b66 b66Var2 = b66.a;
        if (b66Var != b66Var2) {
            b66Var2 = b66.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = n66.a;
        boolean z = j66Var instanceof h66;
        boolean z2 = j66Var instanceof qy3;
        boolean z3 = false;
        if (z && z2) {
            hd3Var = new hd3((qy3) j66Var, (h66) j66Var, (byte) 0);
        } else if (z2) {
            hd3Var = new hd3((qy3) j66Var, null, (byte) 0);
        } else if (z) {
            hd3Var = (h66) j66Var;
        } else {
            Class<?> cls = j66Var.getClass();
            if (n66.b(cls) == 2) {
                Object obj3 = n66.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    tw4[] tw4VarArr = new tw4[size];
                    if (size <= 0) {
                        hd3Var = new qa9(tw4VarArr, (byte) 1);
                    } else {
                        n66.a((Constructor) list.get(0), j66Var);
                        throw null;
                    }
                } else {
                    n66.a((Constructor) list.get(0), j66Var);
                    throw null;
                }
            } else {
                hd3Var = new hd3(j66Var);
            }
        }
        obj2.b = hd3Var;
        obj2.a = b66Var2;
        ea4 ea4Var = this.a;
        fx9 h = ea4Var.h(j66Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = ea4Var.e;
            fx9 fx9Var = new fx9(j66Var, obj2);
            ea4Var.d++;
            fx9 fx9Var2 = ea4Var.b;
            if (fx9Var2 == null) {
                ea4Var.a = fx9Var;
                ea4Var.b = fx9Var;
            } else {
                fx9Var2.c = fx9Var;
                fx9Var.d = fx9Var2;
                ea4Var.b = fx9Var;
            }
            hashMap2.put(j66Var, fx9Var);
            obj = null;
        }
        if (((l66) obj) != null || (k66Var = (k66) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        b66 c = c(j66Var);
        this.d++;
        while (obj2.a.compareTo(c) < 0 && this.a.e.containsKey(j66Var)) {
            b66 b66Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(b66Var3);
            y56 y56Var = a66.Companion;
            b66 b66Var4 = obj2.a;
            y56Var.getClass();
            b66Var4.getClass();
            int ordinal = b66Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        a66Var = null;
                    } else {
                        a66Var = a66.ON_RESUME;
                    }
                } else {
                    a66Var = a66.ON_START;
                }
            } else {
                a66Var = a66.ON_CREATE;
            }
            if (a66Var != null) {
                obj2.a(k66Var, a66Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(j66Var);
            } else {
                a95.n(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(j66 j66Var) {
        j66Var.getClass();
        d("removeObserver");
        this.a.i(j66Var);
    }

    public final b66 c(j66 j66Var) {
        fx9 fx9Var;
        b66 b66Var;
        HashMap hashMap = this.a.e;
        b66 b66Var2 = null;
        if (hashMap.containsKey(j66Var)) {
            fx9Var = ((fx9) hashMap.get(j66Var)).d;
        } else {
            fx9Var = null;
        }
        if (fx9Var != null) {
            b66Var = ((l66) fx9Var.b).a;
        } else {
            b66Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            b66Var2 = (b66) m00.g(1, arrayList);
        }
        b66 b66Var3 = this.b;
        if (b66Var == null || b66Var.compareTo(b66Var3) >= 0) {
            b66Var = b66Var3;
        }
        if (b66Var2 != null && b66Var2.compareTo(b66Var) < 0) {
            return b66Var2;
        }
        return b66Var;
    }

    public final void d(String str) {
        wr.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(rw6.o("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(a66 a66Var) {
        a66Var.getClass();
        d("handleLifecycleEvent");
        f(a66Var.a());
    }

    public final void f(b66 b66Var) {
        b66 b66Var2 = this.b;
        if (b66Var2 != b66Var) {
            b66 b66Var3 = b66.b;
            b66 b66Var4 = b66.a;
            if (b66Var2 == b66Var3 && b66Var == b66Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(b66Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = b66Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == b66Var4) {
                    this.a = new ea4();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m66.g():void");
    }
}
