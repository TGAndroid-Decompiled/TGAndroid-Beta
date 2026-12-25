package defpackage;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class pb5 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final sb5 c;

    public pb5(sb5 sb5Var) {
        this.c = sb5Var;
    }

    public static void a(a97 a97Var, int i, Object obj, int i2) {
        e97 e97Var;
        e97 e97Var2;
        boolean z;
        g97 g97Var = a97Var.a;
        z87 z87Var = a97Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    z87Var.l((i97) obj);
                    return;
                }
                return;
            }
            d97 d97Var = (d97) obj;
            switch (i) {
                case 513:
                    z87Var.a();
                    return;
                case 514:
                    z87Var.c();
                    return;
                case 515:
                    z87Var.b();
                    return;
                default:
                    return;
            }
        }
        if (i != 264 && i != 262) {
            e97Var = (e97) obj;
        } else {
            e97Var = (e97) ((md8) obj).b;
        }
        if (i != 264 && i != 262) {
            e97Var2 = null;
        } else {
            e97Var2 = (e97) ((md8) obj).a;
        }
        if (e97Var != null) {
            boolean z2 = true;
            if ((a97Var.d & 2) == 0 && !e97Var.h(a97Var.c)) {
                i97 i97Var = g97.c().u;
                if (i97Var == null) {
                    z = false;
                } else {
                    z = i97Var.d;
                }
                z2 = (z && e97Var.d() && i == 262 && i2 == 3 && e97Var2 != null) ? true ^ e97Var2.d() : false;
            }
            if (z2) {
                switch (i) {
                    case 257:
                        z87Var.d(e97Var);
                        return;
                    case 258:
                        z87Var.f(e97Var);
                        return;
                    case 259:
                        z87Var.e(e97Var);
                        return;
                    case 260:
                        z87Var.k(e97Var);
                        return;
                    case 261:
                        z87Var.getClass();
                        return;
                    case 262:
                        z87Var.h(g97Var, e97Var, i2);
                        return;
                    case 263:
                        z87Var.j(g97Var, e97Var, i2);
                        return;
                    case 264:
                        z87Var.h(g97Var, e97Var, i2);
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
        sb5 sb5Var = this.c;
        ArrayList arrayList2 = sb5Var.i;
        kv8 kv8Var = sb5Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && sb5Var.e().c.equals(((e97) obj).c)) {
            sb5Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i != 262) {
            if (i != 264) {
                switch (i) {
                    case 257:
                        kv8Var.v((e97) obj);
                        break;
                    case 258:
                        kv8Var.w((e97) obj);
                        break;
                    case 259:
                        e97 e97Var = (e97) obj;
                        kv8Var.getClass();
                        if (e97Var.c() != kv8Var && (q = kv8Var.q(e97Var)) >= 0) {
                            kv8Var.C((jv8) kv8Var.L.get(q));
                            break;
                        }
                        break;
                }
            } else {
                e97 e97Var2 = (e97) ((md8) obj).b;
                arrayList3.add(e97Var2);
                kv8Var.v(e97Var2);
                kv8Var.x(e97Var2);
            }
        } else {
            e97 e97Var3 = (e97) ((md8) obj).b;
            kv8Var.x(e97Var3);
            if (sb5Var.v != null && e97Var3.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    kv8Var.w((e97) obj2);
                }
                arrayList3.clear();
            }
        }
        try {
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 >= 0) {
                    g97 g97Var = (g97) ((WeakReference) arrayList2.get(size2)).get();
                    if (g97Var == null) {
                        arrayList2.remove(size2);
                    } else {
                        arrayList.addAll(g97Var.b);
                    }
                } else {
                    int size3 = arrayList.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        a((a97) obj3, i, obj, i2);
                    }
                    return;
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}
