package defpackage;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class q45 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final t45 c;

    public q45(t45 t45Var) {
        this.c = t45Var;
    }

    public static void a(tz6 tz6Var, int i, Object obj, int i2) {
        xz6 xz6Var;
        xz6 xz6Var2;
        boolean z;
        zz6 zz6Var = tz6Var.a;
        sz6 sz6Var = tz6Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    sz6Var.l((b07) obj);
                    return;
                }
                return;
            }
            wz6 wz6Var = (wz6) obj;
            switch (i) {
                case 513:
                    sz6Var.a();
                    return;
                case 514:
                    sz6Var.c();
                    return;
                case 515:
                    sz6Var.b();
                    return;
                default:
                    return;
            }
        }
        if (i != 264 && i != 262) {
            xz6Var = (xz6) obj;
        } else {
            xz6Var = (xz6) ((v38) obj).b;
        }
        if (i != 264 && i != 262) {
            xz6Var2 = null;
        } else {
            xz6Var2 = (xz6) ((v38) obj).a;
        }
        if (xz6Var != null) {
            boolean z2 = true;
            if ((tz6Var.d & 2) == 0 && !xz6Var.h(tz6Var.c)) {
                b07 b07Var = zz6.c().u;
                if (b07Var == null) {
                    z = false;
                } else {
                    z = b07Var.d;
                }
                z2 = (z && xz6Var.d() && i == 262 && i2 == 3 && xz6Var2 != null) ? true ^ xz6Var2.d() : false;
            }
            if (z2) {
                switch (i) {
                    case 257:
                        sz6Var.d(xz6Var);
                        return;
                    case 258:
                        sz6Var.f(xz6Var);
                        return;
                    case 259:
                        sz6Var.e(xz6Var);
                        return;
                    case 260:
                        sz6Var.k(xz6Var);
                        return;
                    case 261:
                        sz6Var.getClass();
                        return;
                    case 262:
                        sz6Var.h(zz6Var, xz6Var, i2);
                        return;
                    case 263:
                        sz6Var.j(zz6Var, xz6Var, i2);
                        return;
                    case 264:
                        sz6Var.h(zz6Var, xz6Var, i2);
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
        t45 t45Var = this.c;
        ArrayList arrayList2 = t45Var.i;
        tk8 tk8Var = t45Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && t45Var.e().c.equals(((xz6) obj).c)) {
            t45Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i != 262) {
            if (i != 264) {
                switch (i) {
                    case 257:
                        tk8Var.v((xz6) obj);
                        break;
                    case 258:
                        tk8Var.w((xz6) obj);
                        break;
                    case 259:
                        xz6 xz6Var = (xz6) obj;
                        tk8Var.getClass();
                        if (xz6Var.c() != tk8Var && (q = tk8Var.q(xz6Var)) >= 0) {
                            tk8Var.C((sk8) tk8Var.L.get(q));
                            break;
                        }
                        break;
                }
            } else {
                xz6 xz6Var2 = (xz6) ((v38) obj).b;
                arrayList3.add(xz6Var2);
                tk8Var.v(xz6Var2);
                tk8Var.x(xz6Var2);
            }
        } else {
            xz6 xz6Var3 = (xz6) ((v38) obj).b;
            tk8Var.x(xz6Var3);
            if (t45Var.v != null && xz6Var3.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    tk8Var.w((xz6) obj2);
                }
                arrayList3.clear();
            }
        }
        try {
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 >= 0) {
                    zz6 zz6Var = (zz6) ((WeakReference) arrayList2.get(size2)).get();
                    if (zz6Var == null) {
                        arrayList2.remove(size2);
                    } else {
                        arrayList.addAll(zz6Var.b);
                    }
                } else {
                    int size3 = arrayList.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        a((tz6) obj3, i, obj, i2);
                    }
                    return;
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}
