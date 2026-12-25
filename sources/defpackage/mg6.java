package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class mg6 extends cg6 {
    public lg4 a;
    public bg6 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final bjb h;

    public mg6(kg6 kg6Var) {
        new AtomicReference(null);
        this.a = new lg4();
        bg6 bg6Var = bg6.b;
        this.b = bg6Var;
        this.g = new ArrayList();
        this.c = new WeakReference(kg6Var);
        this.h = new bjb(bg6Var);
    }

    @Override
    public final void a(jg6 jg6Var) {
        hg6 th3Var;
        Object obj;
        kg6 kg6Var;
        ag6 ag6Var;
        d("addObserver");
        bg6 bg6Var = this.b;
        bg6 bg6Var2 = bg6.a;
        if (bg6Var != bg6Var2) {
            bg6Var2 = bg6.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = ng6.a;
        boolean z = jg6Var instanceof hg6;
        boolean z2 = jg6Var instanceof j44;
        boolean z3 = false;
        if (z && z2) {
            th3Var = new th3((j44) jg6Var, (hg6) jg6Var, (byte) 0);
        } else if (z2) {
            th3Var = new th3((j44) jg6Var, null, (byte) 0);
        } else if (z) {
            th3Var = (hg6) jg6Var;
        } else {
            Class<?> cls = jg6Var.getClass();
            if (ng6.b(cls) == 2) {
                Object obj3 = ng6.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    b45[] b45VarArr = new b45[size];
                    if (size <= 0) {
                        th3Var = new rm9(b45VarArr, (byte) 1);
                    } else {
                        ng6.a((Constructor) list.get(0), jg6Var);
                        throw null;
                    }
                } else {
                    ng6.a((Constructor) list.get(0), jg6Var);
                    throw null;
                }
            } else {
                th3Var = new th3(jg6Var);
            }
        }
        obj2.b = th3Var;
        obj2.a = bg6Var2;
        lg4 lg4Var = this.a;
        l9a c = lg4Var.c(jg6Var);
        if (c != null) {
            obj = c.b;
        } else {
            HashMap hashMap2 = lg4Var.e;
            l9a l9aVar = new l9a(jg6Var, obj2);
            lg4Var.d++;
            l9a l9aVar2 = lg4Var.b;
            if (l9aVar2 == null) {
                lg4Var.a = l9aVar;
                lg4Var.b = l9aVar;
            } else {
                l9aVar2.c = l9aVar;
                l9aVar.d = l9aVar2;
                lg4Var.b = l9aVar;
            }
            hashMap2.put(jg6Var, l9aVar);
            obj = null;
        }
        if (((lg6) obj) != null || (kg6Var = (kg6) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        bg6 c2 = c(jg6Var);
        this.d++;
        while (obj2.a.compareTo(c2) < 0 && this.a.e.containsKey(jg6Var)) {
            bg6 bg6Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(bg6Var3);
            yf6 yf6Var = ag6.Companion;
            bg6 bg6Var4 = obj2.a;
            yf6Var.getClass();
            bg6Var4.getClass();
            int ordinal = bg6Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        ag6Var = null;
                    } else {
                        ag6Var = ag6.ON_RESUME;
                    }
                } else {
                    ag6Var = ag6.ON_START;
                }
            } else {
                ag6Var = ag6.ON_CREATE;
            }
            if (ag6Var != null) {
                obj2.a(kg6Var, ag6Var);
                arrayList.remove(arrayList.size() - 1);
                c2 = c(jg6Var);
            } else {
                bf5.o(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(jg6 jg6Var) {
        jg6Var.getClass();
        d("removeObserver");
        this.a.g(jg6Var);
    }

    public final bg6 c(jg6 jg6Var) {
        l9a l9aVar;
        bg6 bg6Var;
        HashMap hashMap = this.a.e;
        bg6 bg6Var2 = null;
        if (hashMap.containsKey(jg6Var)) {
            l9aVar = ((l9a) hashMap.get(jg6Var)).d;
        } else {
            l9aVar = null;
        }
        if (l9aVar != null) {
            bg6Var = ((lg6) l9aVar.b).a;
        } else {
            bg6Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            bg6Var2 = (bg6) y50.g(1, arrayList);
        }
        bg6 bg6Var3 = this.b;
        if (bg6Var == null || bg6Var.compareTo(bg6Var3) >= 0) {
            bg6Var = bg6Var3;
        }
        if (bg6Var2 != null && bg6Var2.compareTo(bg6Var) < 0) {
            return bg6Var2;
        }
        return bg6Var;
    }

    public final void d(String str) {
        yt.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(jz6.n("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(ag6 ag6Var) {
        ag6Var.getClass();
        d("handleLifecycleEvent");
        f(ag6Var.a());
    }

    public final void f(bg6 bg6Var) {
        bg6 bg6Var2 = this.b;
        if (bg6Var2 != bg6Var) {
            bg6 bg6Var3 = bg6.b;
            bg6 bg6Var4 = bg6.a;
            if (bg6Var2 == bg6Var3 && bg6Var == bg6Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(bg6Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = bg6Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == bg6Var4) {
                    this.a = new lg4();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg6.g():void");
    }
}
