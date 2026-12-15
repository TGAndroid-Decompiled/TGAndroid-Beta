package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class ca6 extends s96 {
    public wb4 a;
    public r96 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final jab h;

    public ca6(aa6 aa6Var) {
        new AtomicReference(null);
        this.a = new wb4();
        r96 r96Var = r96.b;
        this.b = r96Var;
        this.g = new ArrayList();
        this.c = new WeakReference(aa6Var);
        this.h = new jab(r96Var);
    }

    @Override
    public final void a(z96 z96Var) {
        x96 xe3Var;
        Object obj;
        aa6 aa6Var;
        q96 q96Var;
        d("addObserver");
        r96 r96Var = this.b;
        r96 r96Var2 = r96.a;
        if (r96Var != r96Var2) {
            r96Var2 = r96.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = da6.a;
        boolean z = z96Var instanceof x96;
        boolean z2 = z96Var instanceof j04;
        boolean z3 = false;
        if (z && z2) {
            xe3Var = new xe3((j04) z96Var, (x96) z96Var, (byte) 0);
        } else if (z2) {
            xe3Var = new xe3((j04) z96Var, null, (byte) 0);
        } else if (z) {
            xe3Var = (x96) z96Var;
        } else {
            Class<?> cls = z96Var.getClass();
            if (da6.b(cls) == 2) {
                Object obj3 = da6.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    yy4[] yy4VarArr = new yy4[size];
                    if (size <= 0) {
                        xe3Var = new cf9(yy4VarArr, (byte) 1);
                    } else {
                        da6.a((Constructor) list.get(0), z96Var);
                        throw null;
                    }
                } else {
                    da6.a((Constructor) list.get(0), z96Var);
                    throw null;
                }
            } else {
                xe3Var = new xe3(z96Var);
            }
        }
        obj2.b = xe3Var;
        obj2.a = r96Var2;
        wb4 wb4Var = this.a;
        l1a h = wb4Var.h(z96Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = wb4Var.e;
            l1a l1aVar = new l1a(z96Var, obj2);
            wb4Var.d++;
            l1a l1aVar2 = wb4Var.b;
            if (l1aVar2 == null) {
                wb4Var.a = l1aVar;
                wb4Var.b = l1aVar;
            } else {
                l1aVar2.c = l1aVar;
                l1aVar.d = l1aVar2;
                wb4Var.b = l1aVar;
            }
            hashMap2.put(z96Var, l1aVar);
            obj = null;
        }
        if (((ba6) obj) != null || (aa6Var = (aa6) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        r96 c = c(z96Var);
        this.d++;
        while (obj2.a.compareTo(c) < 0 && this.a.e.containsKey(z96Var)) {
            r96 r96Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(r96Var3);
            o96 o96Var = q96.Companion;
            r96 r96Var4 = obj2.a;
            o96Var.getClass();
            r96Var4.getClass();
            int ordinal = r96Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        q96Var = null;
                    } else {
                        q96Var = q96.ON_RESUME;
                    }
                } else {
                    q96Var = q96.ON_START;
                }
            } else {
                q96Var = q96.ON_CREATE;
            }
            if (q96Var != null) {
                obj2.a(aa6Var, q96Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(z96Var);
            } else {
                j95.q(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(z96 z96Var) {
        z96Var.getClass();
        d("removeObserver");
        this.a.i(z96Var);
    }

    public final r96 c(z96 z96Var) {
        l1a l1aVar;
        r96 r96Var;
        HashMap hashMap = this.a.e;
        r96 r96Var2 = null;
        if (hashMap.containsKey(z96Var)) {
            l1aVar = ((l1a) hashMap.get(z96Var)).d;
        } else {
            l1aVar = null;
        }
        if (l1aVar != null) {
            r96Var = ((ba6) l1aVar.b).a;
        } else {
            r96Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            r96Var2 = (r96) o40.h(1, arrayList);
        }
        r96 r96Var3 = this.b;
        if (r96Var == null || r96Var.compareTo(r96Var3) >= 0) {
            r96Var = r96Var3;
        }
        if (r96Var2 != null && r96Var2.compareTo(r96Var) < 0) {
            return r96Var2;
        }
        return r96Var;
    }

    public final void d(String str) {
        ws.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(jo4.x("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(q96 q96Var) {
        q96Var.getClass();
        d("handleLifecycleEvent");
        f(q96Var.a());
    }

    public final void f(r96 r96Var) {
        r96 r96Var2 = this.b;
        if (r96Var2 != r96Var) {
            r96 r96Var3 = r96.b;
            r96 r96Var4 = r96.a;
            if (r96Var2 == r96Var3 && r96Var == r96Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(r96Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = r96Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == r96Var4) {
                    this.a = new wb4();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca6.g():void");
    }
}
