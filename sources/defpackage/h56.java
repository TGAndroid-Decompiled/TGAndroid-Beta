package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class h56 extends x46 {
    public ba4 a;
    public w46 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final e3b h;

    public h56(f56 f56Var) {
        new AtomicReference(null);
        this.a = new ba4();
        w46 w46Var = w46.b;
        this.b = w46Var;
        this.g = new ArrayList();
        this.c = new WeakReference(f56Var);
        this.h = new e3b(w46Var);
    }

    @Override
    public final void a(e56 e56Var) {
        c56 jd3Var;
        Object obj;
        f56 f56Var;
        v46 v46Var;
        d("addObserver");
        w46 w46Var = this.b;
        w46 w46Var2 = w46.a;
        if (w46Var != w46Var2) {
            w46Var2 = w46.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = i56.a;
        boolean z = e56Var instanceof c56;
        boolean z2 = e56Var instanceof ny3;
        boolean z3 = false;
        if (z && z2) {
            jd3Var = new jd3((ny3) e56Var, (c56) e56Var, (byte) 0);
        } else if (z2) {
            jd3Var = new jd3((ny3) e56Var, null, (byte) 0);
        } else if (z) {
            jd3Var = (c56) e56Var;
        } else {
            Class<?> cls = e56Var.getClass();
            if (i56.b(cls) == 2) {
                Object obj3 = i56.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    xv4[] xv4VarArr = new xv4[size];
                    if (size <= 0) {
                        jd3Var = new o89(xv4VarArr, (byte) 1);
                    } else {
                        i56.a((Constructor) list.get(0), e56Var);
                        throw null;
                    }
                } else {
                    i56.a((Constructor) list.get(0), e56Var);
                    throw null;
                }
            } else {
                jd3Var = new jd3(e56Var);
            }
        }
        obj2.b = jd3Var;
        obj2.a = w46Var2;
        ba4 ba4Var = this.a;
        ev9 h = ba4Var.h(e56Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = ba4Var.e;
            ev9 ev9Var = new ev9(e56Var, obj2);
            ba4Var.d++;
            ev9 ev9Var2 = ba4Var.b;
            if (ev9Var2 == null) {
                ba4Var.a = ev9Var;
                ba4Var.b = ev9Var;
            } else {
                ev9Var2.c = ev9Var;
                ev9Var.d = ev9Var2;
                ba4Var.b = ev9Var;
            }
            hashMap2.put(e56Var, ev9Var);
            obj = null;
        }
        if (((g56) obj) != null || (f56Var = (f56) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        w46 c = c(e56Var);
        this.d++;
        while (obj2.a.compareTo(c) < 0 && this.a.e.containsKey(e56Var)) {
            w46 w46Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(w46Var3);
            t46 t46Var = v46.Companion;
            w46 w46Var4 = obj2.a;
            t46Var.getClass();
            w46Var4.getClass();
            int ordinal = w46Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        v46Var = null;
                    } else {
                        v46Var = v46.ON_RESUME;
                    }
                } else {
                    v46Var = v46.ON_START;
                }
            } else {
                v46Var = v46.ON_CREATE;
            }
            if (v46Var != null) {
                obj2.a(f56Var, v46Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(e56Var);
            } else {
                no5.o(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(e56 e56Var) {
        e56Var.getClass();
        d("removeObserver");
        this.a.i(e56Var);
    }

    public final w46 c(e56 e56Var) {
        ev9 ev9Var;
        w46 w46Var;
        HashMap hashMap = this.a.e;
        w46 w46Var2 = null;
        if (hashMap.containsKey(e56Var)) {
            ev9Var = ((ev9) hashMap.get(e56Var)).d;
        } else {
            ev9Var = null;
        }
        if (ev9Var != null) {
            w46Var = ((g56) ev9Var.b).a;
        } else {
            w46Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            w46Var2 = (w46) b10.g(1, arrayList);
        }
        w46 w46Var3 = this.b;
        if (w46Var == null || w46Var.compareTo(w46Var3) >= 0) {
            w46Var = w46Var3;
        }
        if (w46Var2 != null && w46Var2.compareTo(w46Var) < 0) {
            return w46Var2;
        }
        return w46Var;
    }

    public final void d(String str) {
        xs.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(te4.y("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(v46 v46Var) {
        v46Var.getClass();
        d("handleLifecycleEvent");
        f(v46Var.a());
    }

    public final void f(w46 w46Var) {
        w46 w46Var2 = this.b;
        if (w46Var2 != w46Var) {
            w46 w46Var3 = w46.b;
            w46 w46Var4 = w46.a;
            if (w46Var2 == w46Var3 && w46Var == w46Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(w46Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = w46Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == w46Var4) {
                    this.a = new ba4();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h56.g():void");
    }
}
