package defpackage;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class v55 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final y55 c;

    public v55(y55 y55Var) {
        this.c = y55Var;
    }

    public static void a(l27 l27Var, int i, Object obj, int i2) {
        p27 p27Var;
        p27 p27Var2;
        boolean z;
        r27 r27Var = l27Var.a;
        k27 k27Var = l27Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    k27Var.l((t27) obj);
                    return;
                }
                return;
            }
            o27 o27Var = (o27) obj;
            switch (i) {
                case 513:
                    k27Var.a();
                    return;
                case 514:
                    k27Var.c();
                    return;
                case 515:
                    k27Var.b();
                    return;
                default:
                    return;
            }
        }
        if (i != 264 && i != 262) {
            p27Var = (p27) obj;
        } else {
            p27Var = (p27) ((j68) obj).b;
        }
        if (i != 264 && i != 262) {
            p27Var2 = null;
        } else {
            p27Var2 = (p27) ((j68) obj).a;
        }
        if (p27Var != null) {
            boolean z2 = true;
            if ((l27Var.d & 2) == 0 && !p27Var.h(l27Var.c)) {
                t27 t27Var = r27.c().u;
                if (t27Var == null) {
                    z = false;
                } else {
                    z = t27Var.d;
                }
                z2 = (z && p27Var.d() && i == 262 && i2 == 3 && p27Var2 != null) ? true ^ p27Var2.d() : false;
            }
            if (z2) {
                switch (i) {
                    case 257:
                        k27Var.d(p27Var);
                        return;
                    case 258:
                        k27Var.f(p27Var);
                        return;
                    case 259:
                        k27Var.e(p27Var);
                        return;
                    case 260:
                        k27Var.k(p27Var);
                        return;
                    case 261:
                        k27Var.getClass();
                        return;
                    case 262:
                        k27Var.h(r27Var, p27Var, i2);
                        return;
                    case 263:
                        k27Var.j(r27Var, p27Var, i2);
                        return;
                    case 264:
                        k27Var.h(r27Var, p27Var, i2);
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
        y55 y55Var = this.c;
        ArrayList arrayList2 = y55Var.i;
        ho8 ho8Var = y55Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && y55Var.e().c.equals(((p27) obj).c)) {
            y55Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i != 262) {
            if (i != 264) {
                switch (i) {
                    case 257:
                        ho8Var.v((p27) obj);
                        break;
                    case 258:
                        ho8Var.w((p27) obj);
                        break;
                    case 259:
                        p27 p27Var = (p27) obj;
                        ho8Var.getClass();
                        if (p27Var.c() != ho8Var && (q = ho8Var.q(p27Var)) >= 0) {
                            ho8Var.C((go8) ho8Var.I.get(q));
                            break;
                        }
                        break;
                }
            } else {
                p27 p27Var2 = (p27) ((j68) obj).b;
                arrayList3.add(p27Var2);
                ho8Var.v(p27Var2);
                ho8Var.x(p27Var2);
            }
        } else {
            p27 p27Var3 = (p27) ((j68) obj).b;
            ho8Var.x(p27Var3);
            if (y55Var.v != null && p27Var3.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    ho8Var.w((p27) obj2);
                }
                arrayList3.clear();
            }
        }
        try {
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 >= 0) {
                    r27 r27Var = (r27) ((WeakReference) arrayList2.get(size2)).get();
                    if (r27Var == null) {
                        arrayList2.remove(size2);
                    } else {
                        arrayList.addAll(r27Var.b);
                    }
                } else {
                    int size3 = arrayList.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        a((l27) obj3, i, obj, i2);
                    }
                    return;
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}
