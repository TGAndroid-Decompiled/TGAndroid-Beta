package defpackage;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class q35 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final t35 c;

    public q35(t35 t35Var) {
        this.c = t35Var;
    }

    public static void a(n07 n07Var, int i, Object obj, int i2) {
        r07 r07Var;
        r07 r07Var2;
        boolean z;
        t07 t07Var = n07Var.a;
        m07 m07Var = n07Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    m07Var.l((v07) obj);
                    return;
                }
                return;
            }
            q07 q07Var = (q07) obj;
            switch (i) {
                case 513:
                    m07Var.a();
                    return;
                case 514:
                    m07Var.c();
                    return;
                case 515:
                    m07Var.b();
                    return;
                default:
                    return;
            }
        }
        if (i != 264 && i != 262) {
            r07Var = (r07) obj;
        } else {
            r07Var = (r07) ((z38) obj).b;
        }
        if (i != 264 && i != 262) {
            r07Var2 = null;
        } else {
            r07Var2 = (r07) ((z38) obj).a;
        }
        if (r07Var != null) {
            boolean z2 = true;
            if ((n07Var.d & 2) == 0 && !r07Var.h(n07Var.c)) {
                v07 v07Var = t07.c().u;
                if (v07Var == null) {
                    z = false;
                } else {
                    z = v07Var.d;
                }
                z2 = (z && r07Var.d() && i == 262 && i2 == 3 && r07Var2 != null) ? true ^ r07Var2.d() : false;
            }
            if (z2) {
                switch (i) {
                    case 257:
                        m07Var.d(r07Var);
                        return;
                    case 258:
                        m07Var.f(r07Var);
                        return;
                    case 259:
                        m07Var.e(r07Var);
                        return;
                    case 260:
                        m07Var.k(r07Var);
                        return;
                    case 261:
                        m07Var.getClass();
                        return;
                    case 262:
                        m07Var.h(t07Var, r07Var, i2);
                        return;
                    case 263:
                        m07Var.j(t07Var, r07Var, i2);
                        return;
                    case 264:
                        m07Var.h(t07Var, r07Var, i2);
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
        t35 t35Var = this.c;
        ArrayList arrayList2 = t35Var.i;
        xl8 xl8Var = t35Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && t35Var.e().c.equals(((r07) obj).c)) {
            t35Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i != 262) {
            if (i != 264) {
                switch (i) {
                    case 257:
                        xl8Var.v((r07) obj);
                        break;
                    case 258:
                        xl8Var.w((r07) obj);
                        break;
                    case 259:
                        r07 r07Var = (r07) obj;
                        xl8Var.getClass();
                        if (r07Var.c() != xl8Var && (q = xl8Var.q(r07Var)) >= 0) {
                            xl8Var.C((wl8) xl8Var.I.get(q));
                            break;
                        }
                        break;
                }
            } else {
                r07 r07Var2 = (r07) ((z38) obj).b;
                arrayList3.add(r07Var2);
                xl8Var.v(r07Var2);
                xl8Var.x(r07Var2);
            }
        } else {
            r07 r07Var3 = (r07) ((z38) obj).b;
            xl8Var.x(r07Var3);
            if (t35Var.v != null && r07Var3.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    xl8Var.w((r07) obj2);
                }
                arrayList3.clear();
            }
        }
        try {
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 >= 0) {
                    t07 t07Var = (t07) ((WeakReference) arrayList2.get(size2)).get();
                    if (t07Var == null) {
                        arrayList2.remove(size2);
                    } else {
                        arrayList.addAll(t07Var.b);
                    }
                } else {
                    int size3 = arrayList.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        a((n07) obj3, i, obj, i2);
                    }
                    return;
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}
