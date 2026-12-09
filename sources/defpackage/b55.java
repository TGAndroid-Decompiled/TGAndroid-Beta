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

    public static void a(x17 x17Var, int i, Object obj, int i2) {
        b27 b27Var;
        b27 b27Var2;
        boolean z;
        d27 d27Var = x17Var.a;
        w17 w17Var = x17Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    w17Var.l((f27) obj);
                    return;
                }
                return;
            }
            a27 a27Var = (a27) obj;
            switch (i) {
                case 513:
                    w17Var.a();
                    return;
                case 514:
                    w17Var.c();
                    return;
                case 515:
                    w17Var.b();
                    return;
                default:
                    return;
            }
        }
        if (i != 264 && i != 262) {
            b27Var = (b27) obj;
        } else {
            b27Var = (b27) ((n58) obj).b;
        }
        if (i != 264 && i != 262) {
            b27Var2 = null;
        } else {
            b27Var2 = (b27) ((n58) obj).a;
        }
        if (b27Var != null) {
            boolean z2 = true;
            if ((x17Var.d & 2) == 0 && !b27Var.h(x17Var.c)) {
                f27 f27Var = d27.c().u;
                if (f27Var == null) {
                    z = false;
                } else {
                    z = f27Var.d;
                }
                z2 = (z && b27Var.d() && i == 262 && i2 == 3 && b27Var2 != null) ? true ^ b27Var2.d() : false;
            }
            if (z2) {
                switch (i) {
                    case 257:
                        w17Var.d(b27Var);
                        return;
                    case 258:
                        w17Var.f(b27Var);
                        return;
                    case 259:
                        w17Var.e(b27Var);
                        return;
                    case 260:
                        w17Var.k(b27Var);
                        return;
                    case 261:
                        w17Var.getClass();
                        return;
                    case 262:
                        w17Var.h(d27Var, b27Var, i2);
                        return;
                    case 263:
                        w17Var.j(d27Var, b27Var, i2);
                        return;
                    case 264:
                        w17Var.h(d27Var, b27Var, i2);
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
        ln8 ln8Var = e55Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && e55Var.e().c.equals(((b27) obj).c)) {
            e55Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i != 262) {
            if (i != 264) {
                switch (i) {
                    case 257:
                        ln8Var.v((b27) obj);
                        break;
                    case 258:
                        ln8Var.w((b27) obj);
                        break;
                    case 259:
                        b27 b27Var = (b27) obj;
                        ln8Var.getClass();
                        if (b27Var.c() != ln8Var && (q = ln8Var.q(b27Var)) >= 0) {
                            ln8Var.C((kn8) ln8Var.I.get(q));
                            break;
                        }
                        break;
                }
            } else {
                b27 b27Var2 = (b27) ((n58) obj).b;
                arrayList3.add(b27Var2);
                ln8Var.v(b27Var2);
                ln8Var.x(b27Var2);
            }
        } else {
            b27 b27Var3 = (b27) ((n58) obj).b;
            ln8Var.x(b27Var3);
            if (e55Var.v != null && b27Var3.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    ln8Var.w((b27) obj2);
                }
                arrayList3.clear();
            }
        }
        try {
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 >= 0) {
                    d27 d27Var = (d27) ((WeakReference) arrayList2.get(size2)).get();
                    if (d27Var == null) {
                        arrayList2.remove(size2);
                    } else {
                        arrayList.addAll(d27Var.b);
                    }
                } else {
                    int size3 = arrayList.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        a((x17) obj3, i, obj, i2);
                    }
                    return;
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}
