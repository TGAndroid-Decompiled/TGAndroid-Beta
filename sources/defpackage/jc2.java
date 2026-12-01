package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class jc2 implements Runnable {
    public final byte a;
    public final yc2 b;

    public jc2(yc2 yc2Var, byte b) {
        this.a = b;
        this.b = yc2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        yc2 yc2Var = this.b;
        switch (b) {
            case 0:
                yc2Var.r2();
                return;
            case 1:
                yc2Var.s2();
                return;
            case 2:
                re9 re9Var = yc2Var.x;
                re9Var.a(yc2Var.lc);
                re9Var.a(yc2Var.mc);
                yc2Var.k3();
                a87 a87Var = yc2Var.Q5;
                if (a87Var != null) {
                    a87Var.n0(null);
                    a87 a87Var2 = yc2Var.Q5;
                    if (a87Var2.z != null) {
                        a87Var2.z = null;
                        a87Var2.k0();
                    }
                    sc2 sc2Var = yc2Var.fb;
                    if (sc2Var != null) {
                        sc2Var.D0(yc2Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                if (yc2Var.e8 && !yc2Var.f8 && yc2Var.g8) {
                    yc2Var.f8 = true;
                    yc2Var.Xa.setState(new int[]{16842919, 16842910});
                    return;
                }
                return;
            case 4:
                yc2Var.Xa.setState(new int[0]);
                yc2Var.invalidate();
                return;
            case 5:
                yc2Var.P5 = false;
                yc2Var.getMessageObject().N0 = true;
                y77 y77Var = yc2Var.q3;
                if (y77Var != null) {
                    ArrayList arrayList = y77Var.e;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((x77) obj).y.clear();
                    }
                }
                y77 y77Var2 = yc2Var.m3;
                if (y77Var2 != null) {
                    ArrayList arrayList2 = y77Var2.e;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((x77) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = yc2Var.Q5.B2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((x77) obj3).y.clear();
                        }
                    }
                }
                yc2Var.invalidate();
                return;
            case 6:
                yc2Var.getMessageObject().C.N0 = true;
                yc2Var.gc.clear();
                yc2Var.invalidate();
                return;
            case 7:
                sc2 sc2Var2 = yc2Var.fb;
                if (sc2Var2 != null) {
                    sc2Var2.D0(yc2Var, false);
                    return;
                }
                return;
            case 8:
                yc2Var.Xa.setState(new int[0]);
                yc2Var.invalidate();
                return;
            case 9:
                yc2Var.post(new jc2(yc2Var, (byte) 5));
                return;
            case 10:
                sc2 sc2Var3 = yc2Var.fb;
                if (sc2Var3 != null) {
                    sc2Var3.Z0(yc2Var);
                    return;
                }
                return;
            case 11:
                yc2Var.k3();
                return;
            case 12:
                int i3 = c69.v;
                if (yc2Var != null) {
                    yc2Var.invalidate();
                }
                if (yc2Var.getParent() instanceof View) {
                    ((View) yc2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                int i4 = c69.v;
                if (yc2Var != null) {
                    yc2Var.invalidate();
                }
                if (yc2Var.getParent() instanceof View) {
                    ((View) yc2Var.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
