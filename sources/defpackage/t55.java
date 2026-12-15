package defpackage;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class t55 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final w55 c;

    public t55(w55 w55Var) {
        this.c = w55Var;
    }

    public static void a(j27 j27Var, int i, Object obj, int i2) {
        n27 n27Var;
        n27 n27Var2;
        boolean z;
        p27 p27Var = j27Var.a;
        i27 i27Var = j27Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    i27Var.l((r27) obj);
                    return;
                }
                return;
            }
            m27 m27Var = (m27) obj;
            switch (i) {
                case 513:
                    i27Var.a();
                    return;
                case 514:
                    i27Var.c();
                    return;
                case 515:
                    i27Var.b();
                    return;
                default:
                    return;
            }
        }
        if (i != 264 && i != 262) {
            n27Var = (n27) obj;
        } else {
            n27Var = (n27) ((h68) obj).b;
        }
        if (i != 264 && i != 262) {
            n27Var2 = null;
        } else {
            n27Var2 = (n27) ((h68) obj).a;
        }
        if (n27Var != null) {
            boolean z2 = true;
            if ((j27Var.d & 2) == 0 && !n27Var.h(j27Var.c)) {
                r27 r27Var = p27.c().u;
                if (r27Var == null) {
                    z = false;
                } else {
                    z = r27Var.d;
                }
                z2 = (z && n27Var.d() && i == 262 && i2 == 3 && n27Var2 != null) ? true ^ n27Var2.d() : false;
            }
            if (z2) {
                switch (i) {
                    case 257:
                        i27Var.d(n27Var);
                        return;
                    case 258:
                        i27Var.f(n27Var);
                        return;
                    case 259:
                        i27Var.e(n27Var);
                        return;
                    case 260:
                        i27Var.k(n27Var);
                        return;
                    case 261:
                        i27Var.getClass();
                        return;
                    case 262:
                        i27Var.h(p27Var, n27Var, i2);
                        return;
                    case 263:
                        i27Var.j(p27Var, n27Var, i2);
                        return;
                    case 264:
                        i27Var.h(p27Var, n27Var, i2);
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
        w55 w55Var = this.c;
        ArrayList arrayList2 = w55Var.i;
        fo8 fo8Var = w55Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && w55Var.e().c.equals(((n27) obj).c)) {
            w55Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i != 262) {
            if (i != 264) {
                switch (i) {
                    case 257:
                        fo8Var.v((n27) obj);
                        break;
                    case 258:
                        fo8Var.w((n27) obj);
                        break;
                    case 259:
                        n27 n27Var = (n27) obj;
                        fo8Var.getClass();
                        if (n27Var.c() != fo8Var && (q = fo8Var.q(n27Var)) >= 0) {
                            fo8Var.C((eo8) fo8Var.I.get(q));
                            break;
                        }
                        break;
                }
            } else {
                n27 n27Var2 = (n27) ((h68) obj).b;
                arrayList3.add(n27Var2);
                fo8Var.v(n27Var2);
                fo8Var.x(n27Var2);
            }
        } else {
            n27 n27Var3 = (n27) ((h68) obj).b;
            fo8Var.x(n27Var3);
            if (w55Var.v != null && n27Var3.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    fo8Var.w((n27) obj2);
                }
                arrayList3.clear();
            }
        }
        try {
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 >= 0) {
                    p27 p27Var = (p27) ((WeakReference) arrayList2.get(size2)).get();
                    if (p27Var == null) {
                        arrayList2.remove(size2);
                    } else {
                        arrayList.addAll(p27Var.b);
                    }
                } else {
                    int size3 = arrayList.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        a((j27) obj3, i, obj, i2);
                    }
                    return;
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}
