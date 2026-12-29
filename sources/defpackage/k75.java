package defpackage;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class k75 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final n75 c;

    public k75(n75 n75Var) {
        this.c = n75Var;
    }

    public static void a(r37 r37Var, int i, Object obj, int i2) {
        v37 v37Var;
        v37 v37Var2;
        boolean z;
        x37 x37Var = r37Var.a;
        q37 q37Var = r37Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    q37Var.l((z37) obj);
                    return;
                }
                return;
            }
            u37 u37Var = (u37) obj;
            switch (i) {
                case 513:
                    q37Var.a();
                    return;
                case 514:
                    q37Var.c();
                    return;
                case 515:
                    q37Var.b();
                    return;
                default:
                    return;
            }
        }
        if (i != 264 && i != 262) {
            v37Var = (v37) obj;
        } else {
            v37Var = (v37) ((f88) obj).b;
        }
        if (i != 264 && i != 262) {
            v37Var2 = null;
        } else {
            v37Var2 = (v37) ((f88) obj).a;
        }
        if (v37Var != null) {
            boolean z2 = true;
            if ((r37Var.d & 2) == 0 && !v37Var.h(r37Var.c)) {
                z37 z37Var = x37.c().u;
                if (z37Var == null) {
                    z = false;
                } else {
                    z = z37Var.d;
                }
                z2 = (z && v37Var.d() && i == 262 && i2 == 3 && v37Var2 != null) ? true ^ v37Var2.d() : false;
            }
            if (z2) {
                switch (i) {
                    case 257:
                        q37Var.d(v37Var);
                        return;
                    case 258:
                        q37Var.f(v37Var);
                        return;
                    case 259:
                        q37Var.e(v37Var);
                        return;
                    case 260:
                        q37Var.k(v37Var);
                        return;
                    case 261:
                        q37Var.getClass();
                        return;
                    case 262:
                        q37Var.h(x37Var, v37Var, i2);
                        return;
                    case 263:
                        q37Var.j(x37Var, v37Var, i2);
                        return;
                    case 264:
                        q37Var.h(x37Var, v37Var, i2);
                        return;
                    default:
                        return;
                }
            }
        }
    }

    public final void b(int i, Object obj) {
        obtainMessage(i, obj).sendToTarget();
    }

    @Override
    public final void handleMessage(Message message) {
        int q;
        ArrayList arrayList = this.a;
        n75 n75Var = this.c;
        ArrayList arrayList2 = n75Var.i;
        np8 np8Var = n75Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && n75Var.e().c.equals(((v37) obj).c)) {
            n75Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i != 262) {
            if (i != 264) {
                switch (i) {
                    case 257:
                        np8Var.v((v37) obj);
                        break;
                    case 258:
                        np8Var.w((v37) obj);
                        break;
                    case 259:
                        v37 v37Var = (v37) obj;
                        np8Var.getClass();
                        if (v37Var.c() != np8Var && (q = np8Var.q(v37Var)) >= 0) {
                            np8Var.C((mp8) np8Var.L.get(q));
                            break;
                        }
                        break;
                }
            } else {
                v37 v37Var2 = (v37) ((f88) obj).b;
                arrayList3.add(v37Var2);
                np8Var.v(v37Var2);
                np8Var.x(v37Var2);
            }
        } else {
            v37 v37Var3 = (v37) ((f88) obj).b;
            np8Var.x(v37Var3);
            if (n75Var.v != null && v37Var3.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    np8Var.w((v37) obj2);
                }
                arrayList3.clear();
            }
        }
        try {
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 >= 0) {
                    x37 x37Var = (x37) ((WeakReference) arrayList2.get(size2)).get();
                    if (x37Var == null) {
                        arrayList2.remove(size2);
                    } else {
                        arrayList.addAll(x37Var.b);
                    }
                } else {
                    int size3 = arrayList.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        a((r37) obj3, i, obj, i2);
                    }
                    return;
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}
