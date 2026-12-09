package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class d96 extends t86 {
    public gb4 a;
    public s86 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final v8b h;

    public d96(b96 b96Var) {
        new AtomicReference(null);
        this.a = new gb4();
        s86 s86Var = s86.b;
        this.b = s86Var;
        this.g = new ArrayList();
        this.c = new WeakReference(b96Var);
        this.h = new v8b(s86Var);
    }

    @Override
    public final void a(a96 a96Var) {
        y86 le3Var;
        Object obj;
        b96 b96Var;
        r86 r86Var;
        d("addObserver");
        s86 s86Var = this.b;
        s86 s86Var2 = s86.a;
        if (s86Var != s86Var2) {
            s86Var2 = s86.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = e96.a;
        boolean z = a96Var instanceof y86;
        boolean z2 = a96Var instanceof uz3;
        boolean z3 = false;
        if (z && z2) {
            le3Var = new le3((uz3) a96Var, (y86) a96Var, (byte) 0);
        } else if (z2) {
            le3Var = new le3((uz3) a96Var, null, (byte) 0);
        } else if (z) {
            le3Var = (y86) a96Var;
        } else {
            Class<?> cls = a96Var.getClass();
            if (e96.b(cls) == 2) {
                Object obj3 = e96.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    hy4[] hy4VarArr = new hy4[size];
                    if (size <= 0) {
                        le3Var = new de9(hy4VarArr, (byte) 1);
                    } else {
                        e96.a((Constructor) list.get(0), a96Var);
                        throw null;
                    }
                } else {
                    e96.a((Constructor) list.get(0), a96Var);
                    throw null;
                }
            } else {
                le3Var = new le3(a96Var);
            }
        }
        obj2.b = le3Var;
        obj2.a = s86Var2;
        gb4 gb4Var = this.a;
        i0a h = gb4Var.h(a96Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = gb4Var.e;
            i0a i0aVar = new i0a(a96Var, obj2);
            gb4Var.d++;
            i0a i0aVar2 = gb4Var.b;
            if (i0aVar2 == null) {
                gb4Var.a = i0aVar;
                gb4Var.b = i0aVar;
            } else {
                i0aVar2.c = i0aVar;
                i0aVar.d = i0aVar2;
                gb4Var.b = i0aVar;
            }
            hashMap2.put(a96Var, i0aVar);
            obj = null;
        }
        if (((c96) obj) != null || (b96Var = (b96) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        s86 c = c(a96Var);
        this.d++;
        while (obj2.a.compareTo(c) < 0 && this.a.e.containsKey(a96Var)) {
            s86 s86Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(s86Var3);
            p86 p86Var = r86.Companion;
            s86 s86Var4 = obj2.a;
            p86Var.getClass();
            s86Var4.getClass();
            int ordinal = s86Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        r86Var = null;
                    } else {
                        r86Var = r86.ON_RESUME;
                    }
                } else {
                    r86Var = r86.ON_START;
                }
            } else {
                r86Var = r86.ON_CREATE;
            }
            if (r86Var != null) {
                obj2.a(b96Var, r86Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(a96Var);
            } else {
                pb5.p(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(a96 a96Var) {
        a96Var.getClass();
        d("removeObserver");
        this.a.i(a96Var);
    }

    public final s86 c(a96 a96Var) {
        i0a i0aVar;
        s86 s86Var;
        HashMap hashMap = this.a.e;
        s86 s86Var2 = null;
        if (hashMap.containsKey(a96Var)) {
            i0aVar = ((i0a) hashMap.get(a96Var)).d;
        } else {
            i0aVar = null;
        }
        if (i0aVar != null) {
            s86Var = ((c96) i0aVar.b).a;
        } else {
            s86Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            s86Var2 = (s86) k10.g(1, arrayList);
        }
        s86 s86Var3 = this.b;
        if (s86Var == null || s86Var.compareTo(s86Var3) >= 0) {
            s86Var = s86Var3;
        }
        if (s86Var2 != null && s86Var2.compareTo(s86Var) < 0) {
            return s86Var2;
        }
        return s86Var;
    }

    public final void d(String str) {
        vs.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(bh4.y("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(r86 r86Var) {
        r86Var.getClass();
        d("handleLifecycleEvent");
        f(r86Var.a());
    }

    public final void f(s86 s86Var) {
        s86 s86Var2 = this.b;
        if (s86Var2 != s86Var) {
            s86 s86Var3 = s86.b;
            s86 s86Var4 = s86.a;
            if (s86Var2 == s86Var3 && s86Var == s86Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(s86Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = s86Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == s86Var4) {
                    this.a = new gb4();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d96.g():void");
    }
}
