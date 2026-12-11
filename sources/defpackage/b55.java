package defpackage;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class b55 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final e55 c;

    public b55(e55 e55Var) {
        this.c = e55Var;
    }

    public static void a(l17 l17Var, int i, Object obj, int i2) {
        p17 p17Var;
        p17 p17Var2;
        boolean z;
        r17 r17Var = l17Var.a;
        k17 k17Var = l17Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    k17Var.l((t17) obj);
                    return;
                }
                return;
            }
            o17 o17Var = (o17) obj;
            switch (i) {
                case 513:
                    k17Var.a();
                    return;
                case 514:
                    k17Var.c();
                    return;
                case 515:
                    k17Var.b();
                    return;
                default:
                    return;
            }
        }
        if (i != 264 && i != 262) {
            p17Var = (p17) obj;
        } else {
            p17Var = (p17) ((c58) obj).b;
        }
        if (i != 264 && i != 262) {
            p17Var2 = null;
        } else {
            p17Var2 = (p17) ((c58) obj).a;
        }
        if (p17Var != null) {
            boolean z2 = true;
            if ((l17Var.d & 2) == 0 && !p17Var.h(l17Var.c)) {
                t17 t17Var = r17.c().u;
                if (t17Var == null) {
                    z = false;
                } else {
                    z = t17Var.d;
                }
                z2 = (z && p17Var.d() && i == 262 && i2 == 3 && p17Var2 != null) ? true ^ p17Var2.d() : false;
            }
            if (z2) {
                switch (i) {
                    case 257:
                        k17Var.d(p17Var);
                        return;
                    case 258:
                        k17Var.f(p17Var);
                        return;
                    case 259:
                        k17Var.e(p17Var);
                        return;
                    case 260:
                        k17Var.k(p17Var);
                        return;
                    case 261:
                        k17Var.getClass();
                        return;
                    case 262:
                        k17Var.h(r17Var, p17Var, i2);
                        return;
                    case 263:
                        k17Var.j(r17Var, p17Var, i2);
                        return;
                    case 264:
                        k17Var.h(r17Var, p17Var, i2);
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
        e55 e55Var = this.c;
        ArrayList arrayList2 = e55Var.i;
        bn8 bn8Var = e55Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && e55Var.e().c.equals(((p17) obj).c)) {
            e55Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i != 262) {
            if (i != 264) {
                switch (i) {
                    case 257:
                        bn8Var.v((p17) obj);
                        break;
                    case 258:
                        bn8Var.w((p17) obj);
                        break;
                    case 259:
                        p17 p17Var = (p17) obj;
                        bn8Var.getClass();
                        if (p17Var.c() != bn8Var && (q = bn8Var.q(p17Var)) >= 0) {
                            bn8Var.C((an8) bn8Var.I.get(q));
                            break;
                        }
                        break;
                }
            } else {
                p17 p17Var2 = (p17) ((c58) obj).b;
                arrayList3.add(p17Var2);
                bn8Var.v(p17Var2);
                bn8Var.x(p17Var2);
            }
        } else {
            p17 p17Var3 = (p17) ((c58) obj).b;
            bn8Var.x(p17Var3);
            if (e55Var.v != null && p17Var3.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    bn8Var.w((p17) obj2);
                }
                arrayList3.clear();
            }
        }
        try {
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 >= 0) {
                    r17 r17Var = (r17) ((WeakReference) arrayList2.get(size2)).get();
                    if (r17Var == null) {
                        arrayList2.remove(size2);
                    } else {
                        arrayList.addAll(r17Var.b);
                    }
                } else {
                    int size3 = arrayList.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        a((l17) obj3, i, obj, i2);
                    }
                    return;
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}
