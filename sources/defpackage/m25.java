package defpackage;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class m25 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final p25 c;

    public m25(p25 p25Var) {
        this.c = p25Var;
    }

    public static void a(iz6 iz6Var, int i, Object obj, int i2) {
        mz6 mz6Var;
        mz6 mz6Var2;
        boolean z;
        oz6 oz6Var = iz6Var.a;
        hz6 hz6Var = iz6Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    hz6Var.l((qz6) obj);
                    return;
                }
                return;
            }
            lz6 lz6Var = (lz6) obj;
            switch (i) {
                case 513:
                    hz6Var.a();
                    return;
                case 514:
                    hz6Var.c();
                    return;
                case 515:
                    hz6Var.b();
                    return;
                default:
                    return;
            }
        }
        if (i != 264 && i != 262) {
            mz6Var = (mz6) obj;
        } else {
            mz6Var = (mz6) ((b28) obj).b;
        }
        if (i != 264 && i != 262) {
            mz6Var2 = null;
        } else {
            mz6Var2 = (mz6) ((b28) obj).a;
        }
        if (mz6Var != null) {
            boolean z2 = true;
            if ((iz6Var.d & 2) == 0 && !mz6Var.h(iz6Var.c)) {
                qz6 qz6Var = oz6.c().u;
                if (qz6Var == null) {
                    z = false;
                } else {
                    z = qz6Var.d;
                }
                z2 = (z && mz6Var.d() && i == 262 && i2 == 3 && mz6Var2 != null) ? true ^ mz6Var2.d() : false;
            }
            if (z2) {
                switch (i) {
                    case 257:
                        hz6Var.d(mz6Var);
                        return;
                    case 258:
                        hz6Var.f(mz6Var);
                        return;
                    case 259:
                        hz6Var.e(mz6Var);
                        return;
                    case 260:
                        hz6Var.k(mz6Var);
                        return;
                    case 261:
                        hz6Var.getClass();
                        return;
                    case 262:
                        hz6Var.h(oz6Var, mz6Var, i2);
                        return;
                    case 263:
                        hz6Var.j(oz6Var, mz6Var, i2);
                        return;
                    case 264:
                        hz6Var.h(oz6Var, mz6Var, i2);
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
        p25 p25Var = this.c;
        ArrayList arrayList2 = p25Var.i;
        ak8 ak8Var = p25Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && p25Var.e().c.equals(((mz6) obj).c)) {
            p25Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i != 262) {
            if (i != 264) {
                switch (i) {
                    case 257:
                        ak8Var.v((mz6) obj);
                        break;
                    case 258:
                        ak8Var.w((mz6) obj);
                        break;
                    case 259:
                        mz6 mz6Var = (mz6) obj;
                        ak8Var.getClass();
                        if (mz6Var.c() != ak8Var && (q = ak8Var.q(mz6Var)) >= 0) {
                            ak8Var.C((zj8) ak8Var.I.get(q));
                            break;
                        }
                        break;
                }
            } else {
                mz6 mz6Var2 = (mz6) ((b28) obj).b;
                arrayList3.add(mz6Var2);
                ak8Var.v(mz6Var2);
                ak8Var.x(mz6Var2);
            }
        } else {
            mz6 mz6Var3 = (mz6) ((b28) obj).b;
            ak8Var.x(mz6Var3);
            if (p25Var.v != null && mz6Var3.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    ak8Var.w((mz6) obj2);
                }
                arrayList3.clear();
            }
        }
        try {
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 >= 0) {
                    oz6 oz6Var = (oz6) ((WeakReference) arrayList2.get(size2)).get();
                    if (oz6Var == null) {
                        arrayList2.remove(size2);
                    } else {
                        arrayList.addAll(oz6Var.b);
                    }
                } else {
                    int size3 = arrayList.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        a((iz6) obj3, i, obj, i2);
                    }
                    return;
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}
