package defpackage;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class s55 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final v55 c;

    public s55(v55 v55Var) {
        this.c = v55Var;
    }

    public static void a(i27 i27Var, int i, Object obj, int i2) {
        m27 m27Var;
        m27 m27Var2;
        boolean z;
        o27 o27Var = i27Var.a;
        h27 h27Var = i27Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    h27Var.l((q27) obj);
                    return;
                }
                return;
            }
            l27 l27Var = (l27) obj;
            switch (i) {
                case 513:
                    h27Var.a();
                    return;
                case 514:
                    h27Var.c();
                    return;
                case 515:
                    h27Var.b();
                    return;
                default:
                    return;
            }
        }
        if (i != 264 && i != 262) {
            m27Var = (m27) obj;
        } else {
            m27Var = (m27) ((g68) obj).b;
        }
        if (i != 264 && i != 262) {
            m27Var2 = null;
        } else {
            m27Var2 = (m27) ((g68) obj).a;
        }
        if (m27Var != null) {
            boolean z2 = true;
            if ((i27Var.d & 2) == 0 && !m27Var.h(i27Var.c)) {
                q27 q27Var = o27.c().u;
                if (q27Var == null) {
                    z = false;
                } else {
                    z = q27Var.d;
                }
                z2 = (z && m27Var.d() && i == 262 && i2 == 3 && m27Var2 != null) ? true ^ m27Var2.d() : false;
            }
            if (z2) {
                switch (i) {
                    case 257:
                        h27Var.d(m27Var);
                        return;
                    case 258:
                        h27Var.f(m27Var);
                        return;
                    case 259:
                        h27Var.e(m27Var);
                        return;
                    case 260:
                        h27Var.k(m27Var);
                        return;
                    case 261:
                        h27Var.getClass();
                        return;
                    case 262:
                        h27Var.h(o27Var, m27Var, i2);
                        return;
                    case 263:
                        h27Var.j(o27Var, m27Var, i2);
                        return;
                    case 264:
                        h27Var.h(o27Var, m27Var, i2);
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
        v55 v55Var = this.c;
        ArrayList arrayList2 = v55Var.i;
        eo8 eo8Var = v55Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && v55Var.e().c.equals(((m27) obj).c)) {
            v55Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i != 262) {
            if (i != 264) {
                switch (i) {
                    case 257:
                        eo8Var.v((m27) obj);
                        break;
                    case 258:
                        eo8Var.w((m27) obj);
                        break;
                    case 259:
                        m27 m27Var = (m27) obj;
                        eo8Var.getClass();
                        if (m27Var.c() != eo8Var && (q = eo8Var.q(m27Var)) >= 0) {
                            eo8Var.C((do8) eo8Var.I.get(q));
                            break;
                        }
                        break;
                }
            } else {
                m27 m27Var2 = (m27) ((g68) obj).b;
                arrayList3.add(m27Var2);
                eo8Var.v(m27Var2);
                eo8Var.x(m27Var2);
            }
        } else {
            m27 m27Var3 = (m27) ((g68) obj).b;
            eo8Var.x(m27Var3);
            if (v55Var.v != null && m27Var3.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    eo8Var.w((m27) obj2);
                }
                arrayList3.clear();
            }
        }
        try {
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 >= 0) {
                    o27 o27Var = (o27) ((WeakReference) arrayList2.get(size2)).get();
                    if (o27Var == null) {
                        arrayList2.remove(size2);
                    } else {
                        arrayList.addAll(o27Var.b);
                    }
                } else {
                    int size3 = arrayList.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        a((i27) obj3, i, obj, i2);
                    }
                    return;
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}
