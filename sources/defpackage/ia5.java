package defpackage;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class ia5 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final la5 c;

    public ia5(la5 la5Var) {
        this.c = la5Var;
    }

    public static void a(d87 d87Var, int i, Object obj, int i2) {
        h87 h87Var;
        h87 h87Var2;
        boolean z;
        j87 j87Var = d87Var.a;
        c87 c87Var = d87Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    c87Var.l((l87) obj);
                    return;
                }
                return;
            }
            g87 g87Var = (g87) obj;
            switch (i) {
                case 513:
                    c87Var.a();
                    return;
                case 514:
                    c87Var.c();
                    return;
                case 515:
                    c87Var.b();
                    return;
                default:
                    return;
            }
        }
        if (i != 264 && i != 262) {
            h87Var = (h87) obj;
        } else {
            h87Var = (h87) ((xc8) obj).b;
        }
        if (i != 264 && i != 262) {
            h87Var2 = null;
        } else {
            h87Var2 = (h87) ((xc8) obj).a;
        }
        if (h87Var != null) {
            boolean z2 = true;
            if ((d87Var.d & 2) == 0 && !h87Var.h(d87Var.c)) {
                l87 l87Var = j87.c().u;
                if (l87Var == null) {
                    z = false;
                } else {
                    z = l87Var.d;
                }
                z2 = (z && h87Var.d() && i == 262 && i2 == 3 && h87Var2 != null) ? true ^ h87Var2.d() : false;
            }
            if (z2) {
                switch (i) {
                    case 257:
                        c87Var.d(h87Var);
                        return;
                    case 258:
                        c87Var.f(h87Var);
                        return;
                    case 259:
                        c87Var.e(h87Var);
                        return;
                    case 260:
                        c87Var.k(h87Var);
                        return;
                    case 261:
                        c87Var.getClass();
                        return;
                    case 262:
                        c87Var.h(j87Var, h87Var, i2);
                        return;
                    case 263:
                        c87Var.j(j87Var, h87Var, i2);
                        return;
                    case 264:
                        c87Var.h(j87Var, h87Var, i2);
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
        la5 la5Var = this.c;
        ArrayList arrayList2 = la5Var.i;
        xu8 xu8Var = la5Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && la5Var.e().c.equals(((h87) obj).c)) {
            la5Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i != 262) {
            if (i != 264) {
                switch (i) {
                    case 257:
                        xu8Var.v((h87) obj);
                        break;
                    case 258:
                        xu8Var.w((h87) obj);
                        break;
                    case 259:
                        h87 h87Var = (h87) obj;
                        xu8Var.getClass();
                        if (h87Var.c() != xu8Var && (q = xu8Var.q(h87Var)) >= 0) {
                            xu8Var.C((wu8) xu8Var.L.get(q));
                            break;
                        }
                        break;
                }
            } else {
                h87 h87Var2 = (h87) ((xc8) obj).b;
                arrayList3.add(h87Var2);
                xu8Var.v(h87Var2);
                xu8Var.x(h87Var2);
            }
        } else {
            h87 h87Var3 = (h87) ((xc8) obj).b;
            xu8Var.x(h87Var3);
            if (la5Var.v != null && h87Var3.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    xu8Var.w((h87) obj2);
                }
                arrayList3.clear();
            }
        }
        try {
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 >= 0) {
                    j87 j87Var = (j87) ((WeakReference) arrayList2.get(size2)).get();
                    if (j87Var == null) {
                        arrayList2.remove(size2);
                    } else {
                        arrayList.addAll(j87Var.b);
                    }
                } else {
                    int size3 = arrayList.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        a((d87) obj3, i, obj, i2);
                    }
                    return;
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}
