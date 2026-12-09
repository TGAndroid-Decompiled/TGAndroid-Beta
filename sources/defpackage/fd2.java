package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class fd2 implements Runnable {
    public final byte a;
    public final vd2 b;

    public fd2(vd2 vd2Var, byte b) {
        this.a = b;
        this.b = vd2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        vd2 vd2Var = this.b;
        switch (b) {
            case 0:
                vd2Var.q2();
                return;
            case 1:
                if (vd2Var.w4.a <= 0) {
                    boolean z = vd2Var.N.p;
                    return;
                }
                return;
            case 2:
                om2 om2Var = vd2Var.w;
                om2Var.a(vd2Var.mc);
                om2Var.a(vd2Var.nc);
                vd2Var.h3();
                pa7 pa7Var = vd2Var.S5;
                if (pa7Var != null) {
                    pa7Var.n0(null);
                    pa7 pa7Var2 = vd2Var.S5;
                    if (pa7Var2.z != null) {
                        pa7Var2.z = null;
                        pa7Var2.k0();
                    }
                    pd2 pd2Var = vd2Var.hb;
                    if (pd2Var != null) {
                        pd2Var.B0(vd2Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                if (vd2Var.g8 && !vd2Var.h8 && vd2Var.i8) {
                    vd2Var.h8 = true;
                    vd2Var.Za.setState(new int[]{16842919, 16842910});
                    return;
                }
                return;
            case 4:
                vd2Var.Za.setState(new int[0]);
                vd2Var.invalidate();
                return;
            case 5:
                vd2Var.R5 = false;
                vd2Var.getMessageObject().N0 = true;
                na7 na7Var = vd2Var.s3;
                if (na7Var != null) {
                    ArrayList arrayList = na7Var.f;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((ma7) obj).y.clear();
                    }
                }
                na7 na7Var2 = vd2Var.o3;
                if (na7Var2 != null) {
                    ArrayList arrayList2 = na7Var2.f;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((ma7) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = vd2Var.S5.B2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((ma7) obj3).y.clear();
                        }
                    }
                }
                vd2Var.invalidate();
                return;
            case 6:
                vd2Var.getMessageObject().C.N0 = true;
                vd2Var.ic.clear();
                vd2Var.invalidate();
                return;
            case 7:
                pd2 pd2Var2 = vd2Var.hb;
                if (pd2Var2 != null) {
                    pd2Var2.B0(vd2Var, false);
                    return;
                }
                return;
            case 8:
                vd2Var.Za.setState(new int[0]);
                vd2Var.invalidate();
                return;
            case 9:
                vd2Var.post(new fd2(vd2Var, (byte) 5));
                return;
            case 10:
                pd2 pd2Var3 = vd2Var.hb;
                if (pd2Var3 != null) {
                    pd2Var3.c1(vd2Var);
                    return;
                }
                return;
            case 11:
                vd2Var.h3();
                return;
            case 12:
                int i3 = t99.v;
                if (vd2Var != null) {
                    vd2Var.invalidate();
                }
                if (vd2Var.getParent() instanceof View) {
                    ((View) vd2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                int i4 = t99.v;
                if (vd2Var != null) {
                    vd2Var.invalidate();
                }
                if (vd2Var.getParent() instanceof View) {
                    ((View) vd2Var.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
