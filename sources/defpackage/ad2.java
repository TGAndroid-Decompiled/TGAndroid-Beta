package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class ad2 implements Runnable {
    public final byte a;
    public final qd2 b;

    public ad2(qd2 qd2Var, byte b) {
        this.a = b;
        this.b = qd2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        qd2 qd2Var = this.b;
        switch (b) {
            case 0:
                qd2Var.q2();
                return;
            case 1:
                if (qd2Var.w4.a <= 0) {
                    boolean z = qd2Var.N.p;
                    return;
                }
                return;
            case 2:
                kt4 kt4Var = qd2Var.w;
                kt4Var.w(qd2Var.mc);
                kt4Var.w(qd2Var.nc);
                qd2Var.h3();
                k97 k97Var = qd2Var.S5;
                if (k97Var != null) {
                    k97Var.n0(null);
                    k97 k97Var2 = qd2Var.S5;
                    if (k97Var2.z != null) {
                        k97Var2.z = null;
                        k97Var2.k0();
                    }
                    kd2 kd2Var = qd2Var.hb;
                    if (kd2Var != null) {
                        kd2Var.z0(qd2Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                if (qd2Var.g8 && !qd2Var.h8 && qd2Var.i8) {
                    qd2Var.h8 = true;
                    qd2Var.Za.setState(new int[]{16842919, 16842910});
                    return;
                }
                return;
            case 4:
                qd2Var.Za.setState(new int[0]);
                qd2Var.invalidate();
                return;
            case 5:
                qd2Var.R5 = false;
                qd2Var.getMessageObject().N0 = true;
                i97 i97Var = qd2Var.s3;
                if (i97Var != null) {
                    ArrayList arrayList = i97Var.f;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((h97) obj).y.clear();
                    }
                }
                i97 i97Var2 = qd2Var.o3;
                if (i97Var2 != null) {
                    ArrayList arrayList2 = i97Var2.f;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((h97) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = qd2Var.S5.B2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((h97) obj3).y.clear();
                        }
                    }
                }
                qd2Var.invalidate();
                return;
            case 6:
                qd2Var.getMessageObject().C.N0 = true;
                qd2Var.ic.clear();
                qd2Var.invalidate();
                return;
            case 7:
                kd2 kd2Var2 = qd2Var.hb;
                if (kd2Var2 != null) {
                    kd2Var2.z0(qd2Var, false);
                    return;
                }
                return;
            case 8:
                qd2Var.Za.setState(new int[0]);
                qd2Var.invalidate();
                return;
            case 9:
                qd2Var.post(new ad2(qd2Var, (byte) 5));
                return;
            case 10:
                kd2 kd2Var3 = qd2Var.hb;
                if (kd2Var3 != null) {
                    kd2Var3.c1(qd2Var);
                    return;
                }
                return;
            case 11:
                qd2Var.h3();
                return;
            case 12:
                int i3 = o89.v;
                if (qd2Var != null) {
                    qd2Var.invalidate();
                }
                if (qd2Var.getParent() instanceof View) {
                    ((View) qd2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                int i4 = o89.v;
                if (qd2Var != null) {
                    qd2Var.invalidate();
                }
                if (qd2Var.getParent() instanceof View) {
                    ((View) qd2Var.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
