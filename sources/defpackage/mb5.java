package defpackage;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class mb5 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final pb5 c;

    public mb5(pb5 pb5Var) {
        this.c = pb5Var;
    }

    public static void a(h97 h97Var, int i, Object obj, int i2) {
        l97 l97Var;
        l97 l97Var2;
        boolean z;
        n97 n97Var = h97Var.a;
        g97 g97Var = h97Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    g97Var.l((p97) obj);
                    return;
                }
                return;
            }
            k97 k97Var = (k97) obj;
            switch (i) {
                case 513:
                    g97Var.a();
                    return;
                case 514:
                    g97Var.c();
                    return;
                case 515:
                    g97Var.b();
                    return;
                default:
                    return;
            }
        }
        if (i != 264 && i != 262) {
            l97Var = (l97) obj;
        } else {
            l97Var = (l97) ((he8) obj).b;
        }
        if (i != 264 && i != 262) {
            l97Var2 = null;
        } else {
            l97Var2 = (l97) ((he8) obj).a;
        }
        if (l97Var != null) {
            boolean z2 = true;
            if ((h97Var.d & 2) == 0 && !l97Var.h(h97Var.c)) {
                p97 p97Var = n97.c().u;
                if (p97Var == null) {
                    z = false;
                } else {
                    z = p97Var.d;
                }
                z2 = (z && l97Var.d() && i == 262 && i2 == 3 && l97Var2 != null) ? true ^ l97Var2.d() : false;
            }
            if (z2) {
                switch (i) {
                    case 257:
                        g97Var.d(l97Var);
                        return;
                    case 258:
                        g97Var.f(l97Var);
                        return;
                    case 259:
                        g97Var.e(l97Var);
                        return;
                    case 260:
                        g97Var.k(l97Var);
                        return;
                    case 261:
                        g97Var.getClass();
                        return;
                    case 262:
                        g97Var.h(n97Var, l97Var, i2);
                        return;
                    case 263:
                        g97Var.j(n97Var, l97Var, i2);
                        return;
                    case 264:
                        g97Var.h(n97Var, l97Var, i2);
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
        pb5 pb5Var = this.c;
        ArrayList arrayList2 = pb5Var.i;
        fw8 fw8Var = pb5Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && pb5Var.e().c.equals(((l97) obj).c)) {
            pb5Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i != 262) {
            if (i != 264) {
                switch (i) {
                    case 257:
                        fw8Var.v((l97) obj);
                        break;
                    case 258:
                        fw8Var.w((l97) obj);
                        break;
                    case 259:
                        l97 l97Var = (l97) obj;
                        fw8Var.getClass();
                        if (l97Var.c() != fw8Var && (q = fw8Var.q(l97Var)) >= 0) {
                            fw8Var.C((ew8) fw8Var.L.get(q));
                            break;
                        }
                        break;
                }
            } else {
                l97 l97Var2 = (l97) ((he8) obj).b;
                arrayList3.add(l97Var2);
                fw8Var.v(l97Var2);
                fw8Var.x(l97Var2);
            }
        } else {
            l97 l97Var3 = (l97) ((he8) obj).b;
            fw8Var.x(l97Var3);
            if (pb5Var.v != null && l97Var3.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    fw8Var.w((l97) obj2);
                }
                arrayList3.clear();
            }
        }
        try {
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 >= 0) {
                    n97 n97Var = (n97) ((WeakReference) arrayList2.get(size2)).get();
                    if (n97Var == null) {
                        arrayList2.remove(size2);
                    } else {
                        arrayList.addAll(n97Var.b);
                    }
                } else {
                    int size3 = arrayList.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        a((h97) obj3, i, obj, i2);
                    }
                    return;
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}
