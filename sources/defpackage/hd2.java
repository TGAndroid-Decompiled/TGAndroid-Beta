package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class hd2 implements Runnable {
    public final byte a;
    public final yd2 b;

    public hd2(yd2 yd2Var, byte b) {
        this.a = b;
        this.b = yd2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        yd2 yd2Var = this.b;
        switch (b) {
            case 0:
                yd2Var.y2();
                return;
            case 1:
                if (yd2Var.x4.a <= 0) {
                    boolean z = yd2Var.O.p;
                    return;
                }
                return;
            case 2:
                vk9 vk9Var = yd2Var.w;
                vk9Var.a(yd2Var.pc);
                vk9Var.a(yd2Var.qc);
                yd2Var.v3();
                fc7 fc7Var = yd2Var.T5;
                if (fc7Var != null) {
                    fc7Var.o0(null);
                    fc7 fc7Var2 = yd2Var.T5;
                    if (fc7Var2.z != null) {
                        fc7Var2.z = null;
                        fc7Var2.l0();
                    }
                    rd2 rd2Var = yd2Var.kb;
                    if (rd2Var != null) {
                        rd2Var.J0(yd2Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                if (yd2Var.j8 && !yd2Var.k8 && yd2Var.l8) {
                    yd2Var.k8 = true;
                    yd2Var.cb.setState(new int[]{16842919, 16842910});
                    return;
                }
                return;
            case 4:
                yd2Var.cb.setState(new int[0]);
                yd2Var.invalidate();
                return;
            case 5:
                yd2Var.S5 = false;
                yd2Var.getMessageObject().N0 = true;
                dc7 dc7Var = yd2Var.t3;
                if (dc7Var != null) {
                    ArrayList arrayList = dc7Var.f;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((cc7) obj).y.clear();
                    }
                }
                dc7 dc7Var2 = yd2Var.p3;
                if (dc7Var2 != null) {
                    ArrayList arrayList2 = dc7Var2.f;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((cc7) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = yd2Var.T5.C2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((cc7) obj3).y.clear();
                        }
                    }
                }
                yd2Var.invalidate();
                return;
            case 6:
                yd2Var.getMessageObject().C.N0 = true;
                yd2Var.lc.clear();
                yd2Var.invalidate();
                return;
            case 7:
                rd2 rd2Var2 = yd2Var.kb;
                if (rd2Var2 != null) {
                    rd2Var2.J0(yd2Var, false);
                    return;
                }
                return;
            case 8:
                yd2Var.cb.setState(new int[0]);
                yd2Var.invalidate();
                return;
            case 9:
                yd2Var.post(new hd2(yd2Var, (byte) 5));
                return;
            case 10:
                rd2 rd2Var3 = yd2Var.kb;
                if (rd2Var3 != null) {
                    rd2Var3.g1(yd2Var);
                    return;
                }
                return;
            case 11:
                yd2Var.v3();
                return;
            case 12:
                int i3 = mc9.v;
                if (yd2Var != null) {
                    yd2Var.invalidate();
                }
                if (yd2Var.getParent() instanceof View) {
                    ((View) yd2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                int i4 = mc9.v;
                if (yd2Var != null) {
                    yd2Var.invalidate();
                }
                if (yd2Var.getParent() instanceof View) {
                    ((View) yd2Var.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
