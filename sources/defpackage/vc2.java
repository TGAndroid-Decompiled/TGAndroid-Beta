package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class vc2 implements Runnable {
    public final byte a;
    public final ld2 b;

    public vc2(ld2 ld2Var, byte b) {
        this.a = b;
        this.b = ld2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        ld2 ld2Var = this.b;
        switch (b) {
            case 0:
                ld2Var.r2();
                return;
            case 1:
                ld2Var.s2();
                return;
            case 2:
                fm2 fm2Var = ld2Var.x;
                fm2Var.a(ld2Var.oc);
                fm2Var.a(ld2Var.pc);
                ld2Var.k3();
                s87 s87Var = ld2Var.T5;
                if (s87Var != null) {
                    s87Var.n0(null);
                    s87 s87Var2 = ld2Var.T5;
                    if (s87Var2.z != null) {
                        s87Var2.z = null;
                        s87Var2.k0();
                    }
                    fd2 fd2Var = ld2Var.ib;
                    if (fd2Var != null) {
                        fd2Var.A0(ld2Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                if (ld2Var.h8 && !ld2Var.i8 && ld2Var.j8) {
                    ld2Var.i8 = true;
                    ld2Var.ab.setState(new int[]{16842919, 16842910});
                    return;
                }
                return;
            case 4:
                ld2Var.ab.setState(new int[0]);
                ld2Var.invalidate();
                return;
            case 5:
                ld2Var.S5 = false;
                ld2Var.getMessageObject().N0 = true;
                q87 q87Var = ld2Var.t3;
                if (q87Var != null) {
                    ArrayList arrayList = q87Var.f;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((p87) obj).y.clear();
                    }
                }
                q87 q87Var2 = ld2Var.p3;
                if (q87Var2 != null) {
                    ArrayList arrayList2 = q87Var2.f;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((p87) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = ld2Var.T5.B2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((p87) obj3).y.clear();
                        }
                    }
                }
                ld2Var.invalidate();
                return;
            case 6:
                ld2Var.getMessageObject().C.N0 = true;
                ld2Var.jc.clear();
                ld2Var.invalidate();
                return;
            case 7:
                fd2 fd2Var2 = ld2Var.ib;
                if (fd2Var2 != null) {
                    fd2Var2.A0(ld2Var, false);
                    return;
                }
                return;
            case 8:
                ld2Var.ab.setState(new int[0]);
                ld2Var.invalidate();
                return;
            case 9:
                ld2Var.post(new vc2(ld2Var, (byte) 5));
                return;
            case 10:
                fd2 fd2Var3 = ld2Var.ib;
                if (fd2Var3 != null) {
                    fd2Var3.Z0(ld2Var);
                    return;
                }
                return;
            case 11:
                ld2Var.k3();
                return;
            case 12:
                int i3 = v69.v;
                if (ld2Var != null) {
                    ld2Var.invalidate();
                }
                if (ld2Var.getParent() instanceof View) {
                    ((View) ld2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                int i4 = v69.v;
                if (ld2Var != null) {
                    ld2Var.invalidate();
                }
                if (ld2Var.getParent() instanceof View) {
                    ((View) ld2Var.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
