package defpackage;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class i35 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final l35 c;

    public i35(l35 l35Var) {
        this.c = l35Var;
    }

    public static void a(c07 c07Var, int i, Object obj, int i2) {
        g07 g07Var;
        g07 g07Var2;
        boolean z;
        i07 i07Var = c07Var.a;
        b07 b07Var = c07Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    b07Var.l((k07) obj);
                    return;
                }
                return;
            }
            f07 f07Var = (f07) obj;
            switch (i) {
                case 513:
                    b07Var.a();
                    return;
                case 514:
                    b07Var.c();
                    return;
                case 515:
                    b07Var.b();
                    return;
                default:
                    return;
            }
        }
        if (i != 264 && i != 262) {
            g07Var = (g07) obj;
        } else {
            g07Var = (g07) ((r28) obj).b;
        }
        if (i != 264 && i != 262) {
            g07Var2 = null;
        } else {
            g07Var2 = (g07) ((r28) obj).a;
        }
        if (g07Var != null) {
            boolean z2 = true;
            if ((c07Var.d & 2) == 0 && !g07Var.h(c07Var.c)) {
                k07 k07Var = i07.c().u;
                if (k07Var == null) {
                    z = false;
                } else {
                    z = k07Var.d;
                }
                z2 = (z && g07Var.d() && i == 262 && i2 == 3 && g07Var2 != null) ? true ^ g07Var2.d() : false;
            }
            if (z2) {
                switch (i) {
                    case 257:
                        b07Var.d(g07Var);
                        return;
                    case 258:
                        b07Var.f(g07Var);
                        return;
                    case 259:
                        b07Var.e(g07Var);
                        return;
                    case 260:
                        b07Var.k(g07Var);
                        return;
                    case 261:
                        b07Var.getClass();
                        return;
                    case 262:
                        b07Var.h(i07Var, g07Var, i2);
                        return;
                    case 263:
                        b07Var.j(i07Var, g07Var, i2);
                        return;
                    case 264:
                        b07Var.h(i07Var, g07Var, i2);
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
        l35 l35Var = this.c;
        ArrayList arrayList2 = l35Var.i;
        qk8 qk8Var = l35Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && l35Var.e().c.equals(((g07) obj).c)) {
            l35Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i != 262) {
            if (i != 264) {
                switch (i) {
                    case 257:
                        qk8Var.v((g07) obj);
                        break;
                    case 258:
                        qk8Var.w((g07) obj);
                        break;
                    case 259:
                        g07 g07Var = (g07) obj;
                        qk8Var.getClass();
                        if (g07Var.c() != qk8Var && (q = qk8Var.q(g07Var)) >= 0) {
                            qk8Var.C((pk8) qk8Var.I.get(q));
                            break;
                        }
                        break;
                }
            } else {
                g07 g07Var2 = (g07) ((r28) obj).b;
                arrayList3.add(g07Var2);
                qk8Var.v(g07Var2);
                qk8Var.x(g07Var2);
            }
        } else {
            g07 g07Var3 = (g07) ((r28) obj).b;
            qk8Var.x(g07Var3);
            if (l35Var.v != null && g07Var3.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    qk8Var.w((g07) obj2);
                }
                arrayList3.clear();
            }
        }
        try {
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 >= 0) {
                    i07 i07Var = (i07) ((WeakReference) arrayList2.get(size2)).get();
                    if (i07Var == null) {
                        arrayList2.remove(size2);
                    } else {
                        arrayList.addAll(i07Var.b);
                    }
                } else {
                    int size3 = arrayList.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        a((c07) obj3, i, obj, i2);
                    }
                    return;
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}
