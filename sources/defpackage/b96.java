package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class b96 extends r86 {
    public fb4 a;
    public q86 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final q8b h;

    public b96(z86 z86Var) {
        new AtomicReference(null);
        this.a = new fb4();
        q86 q86Var = q86.b;
        this.b = q86Var;
        this.g = new ArrayList();
        this.c = new WeakReference(z86Var);
        this.h = new q8b(q86Var);
    }

    @Override
    public final void a(y86 y86Var) {
        w86 je3Var;
        Object obj;
        z86 z86Var;
        p86 p86Var;
        d("addObserver");
        q86 q86Var = this.b;
        q86 q86Var2 = q86.a;
        if (q86Var != q86Var2) {
            q86Var2 = q86.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = c96.a;
        boolean z = y86Var instanceof w86;
        boolean z2 = y86Var instanceof sz3;
        boolean z3 = false;
        if (z && z2) {
            je3Var = new je3((sz3) y86Var, (w86) y86Var, (byte) 0);
        } else if (z2) {
            je3Var = new je3((sz3) y86Var, null, (byte) 0);
        } else if (z) {
            je3Var = (w86) y86Var;
        } else {
            Class<?> cls = y86Var.getClass();
            if (c96.b(cls) == 2) {
                Object obj3 = c96.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    fy4[] fy4VarArr = new fy4[size];
                    if (size <= 0) {
                        je3Var = new ud9(fy4VarArr, (byte) 1);
                    } else {
                        c96.a((Constructor) list.get(0), y86Var);
                        throw null;
                    }
                } else {
                    c96.a((Constructor) list.get(0), y86Var);
                    throw null;
                }
            } else {
                je3Var = new je3(y86Var);
            }
        }
        obj2.b = je3Var;
        obj2.a = q86Var2;
        fb4 fb4Var = this.a;
        zz9 h = fb4Var.h(y86Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = fb4Var.e;
            zz9 zz9Var = new zz9(y86Var, obj2);
            fb4Var.d++;
            zz9 zz9Var2 = fb4Var.b;
            if (zz9Var2 == null) {
                fb4Var.a = zz9Var;
                fb4Var.b = zz9Var;
            } else {
                zz9Var2.c = zz9Var;
                zz9Var.d = zz9Var2;
                fb4Var.b = zz9Var;
            }
            hashMap2.put(y86Var, zz9Var);
            obj = null;
        }
        if (((a96) obj) != null || (z86Var = (z86) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        q86 c = c(y86Var);
        this.d++;
        while (obj2.a.compareTo(c) < 0 && this.a.e.containsKey(y86Var)) {
            q86 q86Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(q86Var3);
            n86 n86Var = p86.Companion;
            q86 q86Var4 = obj2.a;
            n86Var.getClass();
            q86Var4.getClass();
            int ordinal = q86Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        p86Var = null;
                    } else {
                        p86Var = p86.ON_RESUME;
                    }
                } else {
                    p86Var = p86.ON_START;
                }
            } else {
                p86Var = p86.ON_CREATE;
            }
            if (p86Var != null) {
                obj2.a(z86Var, p86Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(y86Var);
            } else {
                pb5.o(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(y86 y86Var) {
        y86Var.getClass();
        d("removeObserver");
        this.a.i(y86Var);
    }

    public final q86 c(y86 y86Var) {
        zz9 zz9Var;
        q86 q86Var;
        HashMap hashMap = this.a.e;
        q86 q86Var2 = null;
        if (hashMap.containsKey(y86Var)) {
            zz9Var = ((zz9) hashMap.get(y86Var)).d;
        } else {
            zz9Var = null;
        }
        if (zz9Var != null) {
            q86Var = ((a96) zz9Var.b).a;
        } else {
            q86Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            q86Var2 = (q86) j10.g(1, arrayList);
        }
        q86 q86Var3 = this.b;
        if (q86Var == null || q86Var.compareTo(q86Var3) >= 0) {
            q86Var = q86Var3;
        }
        if (q86Var2 != null && q86Var2.compareTo(q86Var) < 0) {
            return q86Var2;
        }
        return q86Var;
    }

    public final void d(String str) {
        vs.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(ah4.y("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(p86 p86Var) {
        p86Var.getClass();
        d("handleLifecycleEvent");
        f(p86Var.a());
    }

    public final void f(q86 q86Var) {
        q86 q86Var2 = this.b;
        if (q86Var2 != q86Var) {
            q86 q86Var3 = q86.b;
            q86 q86Var4 = q86.a;
            if (q86Var2 == q86Var3 && q86Var == q86Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(q86Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = q86Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == q86Var4) {
                    this.a = new fb4();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b96.g():void");
    }
}
