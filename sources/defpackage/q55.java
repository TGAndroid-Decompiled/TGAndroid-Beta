package defpackage;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class q55 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final t55 c;

    public q55(t55 t55Var) {
        this.c = t55Var;
    }

    public static void a(f27 f27Var, int i, Object obj, int i2) {
        j27 j27Var;
        j27 j27Var2;
        boolean z;
        l27 l27Var = f27Var.a;
        e27 e27Var = f27Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    e27Var.l((n27) obj);
                    return;
                }
                return;
            }
            i27 i27Var = (i27) obj;
            switch (i) {
                case 513:
                    e27Var.a();
                    return;
                case 514:
                    e27Var.c();
                    return;
                case 515:
                    e27Var.b();
                    return;
                default:
                    return;
            }
        }
        if (i != 264 && i != 262) {
            j27Var = (j27) obj;
        } else {
            j27Var = (j27) ((d68) obj).b;
        }
        if (i != 264 && i != 262) {
            j27Var2 = null;
        } else {
            j27Var2 = (j27) ((d68) obj).a;
        }
        if (j27Var != null) {
            boolean z2 = true;
            if ((f27Var.d & 2) == 0 && !j27Var.h(f27Var.c)) {
                n27 n27Var = l27.c().u;
                if (n27Var == null) {
                    z = false;
                } else {
                    z = n27Var.d;
                }
                z2 = (z && j27Var.d() && i == 262 && i2 == 3 && j27Var2 != null) ? true ^ j27Var2.d() : false;
            }
            if (z2) {
                switch (i) {
                    case 257:
                        e27Var.d(j27Var);
                        return;
                    case 258:
                        e27Var.f(j27Var);
                        return;
                    case 259:
                        e27Var.e(j27Var);
                        return;
                    case 260:
                        e27Var.k(j27Var);
                        return;
                    case 261:
                        e27Var.getClass();
                        return;
                    case 262:
                        e27Var.h(l27Var, j27Var, i2);
                        return;
                    case 263:
                        e27Var.j(l27Var, j27Var, i2);
                        return;
                    case 264:
                        e27Var.h(l27Var, j27Var, i2);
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
        t55 t55Var = this.c;
        ArrayList arrayList2 = t55Var.i;
        bo8 bo8Var = t55Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && t55Var.e().c.equals(((j27) obj).c)) {
            t55Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i != 262) {
            if (i != 264) {
                switch (i) {
                    case 257:
                        bo8Var.v((j27) obj);
                        break;
                    case 258:
                        bo8Var.w((j27) obj);
                        break;
                    case 259:
                        j27 j27Var = (j27) obj;
                        bo8Var.getClass();
                        if (j27Var.c() != bo8Var && (q = bo8Var.q(j27Var)) >= 0) {
                            bo8Var.C((ao8) bo8Var.I.get(q));
                            break;
                        }
                        break;
                }
            } else {
                j27 j27Var2 = (j27) ((d68) obj).b;
                arrayList3.add(j27Var2);
                bo8Var.v(j27Var2);
                bo8Var.x(j27Var2);
            }
        } else {
            j27 j27Var3 = (j27) ((d68) obj).b;
            bo8Var.x(j27Var3);
            if (t55Var.v != null && j27Var3.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    bo8Var.w((j27) obj2);
                }
                arrayList3.clear();
            }
        }
        try {
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 >= 0) {
                    l27 l27Var = (l27) ((WeakReference) arrayList2.get(size2)).get();
                    if (l27Var == null) {
                        arrayList2.remove(size2);
                    } else {
                        arrayList.addAll(l27Var.b);
                    }
                } else {
                    int size3 = arrayList.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        a((f27) obj3, i, obj, i2);
                    }
                    return;
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}
