package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class qb2 implements Runnable {
    public final byte a;
    public final fc2 b;

    public qb2(fc2 fc2Var, byte b) {
        this.a = b;
        this.b = fc2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        fc2 fc2Var = this.b;
        switch (b) {
            case 0:
                fc2Var.r2();
                return;
            case 1:
                fc2Var.s2();
                return;
            case 2:
                yj3 yj3Var = fc2Var.x;
                yj3Var.c(fc2Var.lc);
                yj3Var.c(fc2Var.mc);
                fc2Var.k3();
                a77 a77Var = fc2Var.Q5;
                if (a77Var != null) {
                    a77Var.n0(null);
                    a77 a77Var2 = fc2Var.Q5;
                    if (a77Var2.z != null) {
                        a77Var2.z = null;
                        a77Var2.k0();
                    }
                    zb2 zb2Var = fc2Var.fb;
                    if (zb2Var != null) {
                        zb2Var.A0(fc2Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                if (fc2Var.e8 && !fc2Var.f8 && fc2Var.g8) {
                    fc2Var.f8 = true;
                    fc2Var.Xa.setState(new int[]{16842919, 16842910});
                    return;
                }
                return;
            case 4:
                fc2Var.Xa.setState(new int[0]);
                fc2Var.invalidate();
                return;
            case 5:
                fc2Var.P5 = false;
                fc2Var.getMessageObject().N0 = true;
                y67 y67Var = fc2Var.q3;
                if (y67Var != null) {
                    ArrayList arrayList = y67Var.e;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((x67) obj).y.clear();
                    }
                }
                y67 y67Var2 = fc2Var.m3;
                if (y67Var2 != null) {
                    ArrayList arrayList2 = y67Var2.e;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((x67) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = fc2Var.Q5.B2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((x67) obj3).y.clear();
                        }
                    }
                }
                fc2Var.invalidate();
                return;
            case 6:
                fc2Var.getMessageObject().C.N0 = true;
                fc2Var.gc.clear();
                fc2Var.invalidate();
                return;
            case 7:
                zb2 zb2Var2 = fc2Var.fb;
                if (zb2Var2 != null) {
                    zb2Var2.A0(fc2Var, false);
                    return;
                }
                return;
            case 8:
                fc2Var.Xa.setState(new int[0]);
                fc2Var.invalidate();
                return;
            case 9:
                fc2Var.post(new qb2(fc2Var, (byte) 5));
                return;
            case 10:
                zb2 zb2Var3 = fc2Var.fb;
                if (zb2Var3 != null) {
                    zb2Var3.a1(fc2Var);
                    return;
                }
                return;
            case 11:
                fc2Var.k3();
                return;
            case 12:
                int i3 = a59.v;
                if (fc2Var != null) {
                    fc2Var.invalidate();
                }
                if (fc2Var.getParent() instanceof View) {
                    ((View) fc2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                int i4 = a59.v;
                if (fc2Var != null) {
                    fc2Var.invalidate();
                }
                if (fc2Var.getParent() instanceof View) {
                    ((View) fc2Var.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
