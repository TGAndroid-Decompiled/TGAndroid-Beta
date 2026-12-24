package defpackage;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class sb5 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final vb5 c;

    public sb5(vb5 vb5Var) {
        this.c = vb5Var;
    }

    public static void a(p97 p97Var, int i, Object obj, int i2) {
        t97 t97Var;
        t97 t97Var2;
        boolean z;
        v97 v97Var = p97Var.a;
        o97 o97Var = p97Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    o97Var.l((x97) obj);
                    return;
                }
                return;
            }
            s97 s97Var = (s97) obj;
            switch (i) {
                case 513:
                    o97Var.a();
                    return;
                case 514:
                    o97Var.c();
                    return;
                case 515:
                    o97Var.b();
                    return;
                default:
                    return;
            }
        }
        if (i != 264 && i != 262) {
            t97Var = (t97) obj;
        } else {
            t97Var = (t97) ((me8) obj).b;
        }
        if (i != 264 && i != 262) {
            t97Var2 = null;
        } else {
            t97Var2 = (t97) ((me8) obj).a;
        }
        if (t97Var != null) {
            boolean z2 = true;
            if ((p97Var.d & 2) == 0 && !t97Var.h(p97Var.c)) {
                x97 x97Var = v97.c().u;
                if (x97Var == null) {
                    z = false;
                } else {
                    z = x97Var.d;
                }
                z2 = (z && t97Var.d() && i == 262 && i2 == 3 && t97Var2 != null) ? true ^ t97Var2.d() : false;
            }
            if (z2) {
                switch (i) {
                    case 257:
                        o97Var.d(t97Var);
                        return;
                    case 258:
                        o97Var.f(t97Var);
                        return;
                    case 259:
                        o97Var.e(t97Var);
                        return;
                    case 260:
                        o97Var.k(t97Var);
                        return;
                    case 261:
                        o97Var.getClass();
                        return;
                    case 262:
                        o97Var.h(v97Var, t97Var, i2);
                        return;
                    case 263:
                        o97Var.j(v97Var, t97Var, i2);
                        return;
                    case 264:
                        o97Var.h(v97Var, t97Var, i2);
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
        vb5 vb5Var = this.c;
        ArrayList arrayList2 = vb5Var.i;
        kw8 kw8Var = vb5Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && vb5Var.e().c.equals(((t97) obj).c)) {
            vb5Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i != 262) {
            if (i != 264) {
                switch (i) {
                    case 257:
                        kw8Var.v((t97) obj);
                        break;
                    case 258:
                        kw8Var.w((t97) obj);
                        break;
                    case 259:
                        t97 t97Var = (t97) obj;
                        kw8Var.getClass();
                        if (t97Var.c() != kw8Var && (q = kw8Var.q(t97Var)) >= 0) {
                            kw8Var.C((jw8) kw8Var.L.get(q));
                            break;
                        }
                        break;
                }
            } else {
                t97 t97Var2 = (t97) ((me8) obj).b;
                arrayList3.add(t97Var2);
                kw8Var.v(t97Var2);
                kw8Var.x(t97Var2);
            }
        } else {
            t97 t97Var3 = (t97) ((me8) obj).b;
            kw8Var.x(t97Var3);
            if (vb5Var.v != null && t97Var3.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    kw8Var.w((t97) obj2);
                }
                arrayList3.clear();
            }
        }
        try {
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 >= 0) {
                    v97 v97Var = (v97) ((WeakReference) arrayList2.get(size2)).get();
                    if (v97Var == null) {
                        arrayList2.remove(size2);
                    } else {
                        arrayList.addAll(v97Var.b);
                    }
                } else {
                    int size3 = arrayList.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        a((p97) obj3, i, obj, i2);
                    }
                    return;
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}
