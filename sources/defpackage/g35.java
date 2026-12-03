package defpackage;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class g35 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final j35 c;

    public g35(j35 j35Var) {
        this.c = j35Var;
    }

    public static void a(b07 b07Var, int i, Object obj, int i2) {
        f07 f07Var;
        f07 f07Var2;
        boolean z;
        h07 h07Var = b07Var.a;
        a07 a07Var = b07Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    a07Var.l((j07) obj);
                    return;
                }
                return;
            }
            e07 e07Var = (e07) obj;
            switch (i) {
                case 513:
                    a07Var.a();
                    return;
                case 514:
                    a07Var.c();
                    return;
                case 515:
                    a07Var.b();
                    return;
                default:
                    return;
            }
        }
        if (i != 264 && i != 262) {
            f07Var = (f07) obj;
        } else {
            f07Var = (f07) ((q28) obj).b;
        }
        if (i != 264 && i != 262) {
            f07Var2 = null;
        } else {
            f07Var2 = (f07) ((q28) obj).a;
        }
        if (f07Var != null) {
            boolean z2 = true;
            if ((b07Var.d & 2) == 0 && !f07Var.h(b07Var.c)) {
                j07 j07Var = h07.c().u;
                if (j07Var == null) {
                    z = false;
                } else {
                    z = j07Var.d;
                }
                z2 = (z && f07Var.d() && i == 262 && i2 == 3 && f07Var2 != null) ? true ^ f07Var2.d() : false;
            }
            if (z2) {
                switch (i) {
                    case 257:
                        a07Var.d(f07Var);
                        return;
                    case 258:
                        a07Var.f(f07Var);
                        return;
                    case 259:
                        a07Var.e(f07Var);
                        return;
                    case 260:
                        a07Var.k(f07Var);
                        return;
                    case 261:
                        a07Var.getClass();
                        return;
                    case 262:
                        a07Var.h(h07Var, f07Var, i2);
                        return;
                    case 263:
                        a07Var.j(h07Var, f07Var, i2);
                        return;
                    case 264:
                        a07Var.h(h07Var, f07Var, i2);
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
        j35 j35Var = this.c;
        ArrayList arrayList2 = j35Var.i;
        pk8 pk8Var = j35Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && j35Var.e().c.equals(((f07) obj).c)) {
            j35Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i != 262) {
            if (i != 264) {
                switch (i) {
                    case 257:
                        pk8Var.v((f07) obj);
                        break;
                    case 258:
                        pk8Var.w((f07) obj);
                        break;
                    case 259:
                        f07 f07Var = (f07) obj;
                        pk8Var.getClass();
                        if (f07Var.c() != pk8Var && (q = pk8Var.q(f07Var)) >= 0) {
                            pk8Var.C((ok8) pk8Var.I.get(q));
                            break;
                        }
                        break;
                }
            } else {
                f07 f07Var2 = (f07) ((q28) obj).b;
                arrayList3.add(f07Var2);
                pk8Var.v(f07Var2);
                pk8Var.x(f07Var2);
            }
        } else {
            f07 f07Var3 = (f07) ((q28) obj).b;
            pk8Var.x(f07Var3);
            if (j35Var.v != null && f07Var3.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    pk8Var.w((f07) obj2);
                }
                arrayList3.clear();
            }
        }
        try {
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 >= 0) {
                    h07 h07Var = (h07) ((WeakReference) arrayList2.get(size2)).get();
                    if (h07Var == null) {
                        arrayList2.remove(size2);
                    } else {
                        arrayList.addAll(h07Var.b);
                    }
                } else {
                    int size3 = arrayList.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        a((b07) obj3, i, obj, i2);
                    }
                    return;
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}
