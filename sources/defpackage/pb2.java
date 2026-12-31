package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class pb2 implements Runnable {
    public final byte a;
    public final hc2 b;

    public pb2(hc2 hc2Var, byte b) {
        this.a = b;
        this.b = hc2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        hc2 hc2Var = this.b;
        switch (b) {
            case 0:
                hc2Var.B2();
                return;
            case 1:
                if (hc2Var.A4.a <= 0) {
                    boolean z = hc2Var.R.p;
                    return;
                }
                return;
            case 2:
                hc2Var.z3();
                return;
            case 3:
                le9 le9Var = hc2Var.w;
                le9Var.a(hc2Var.Kc);
                le9Var.a(hc2Var.Lc);
                hc2Var.z3();
                z77 z77Var = hc2Var.W5;
                if (z77Var != null) {
                    z77Var.o0(null);
                    z77 z77Var2 = hc2Var.W5;
                    if (z77Var2.z != null) {
                        z77Var2.z = null;
                        z77Var2.l0();
                    }
                    ac2 ac2Var = hc2Var.Eb;
                    if (ac2Var != null) {
                        ac2Var.E0(hc2Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (hc2Var.m8 && !hc2Var.n8 && hc2Var.o8) {
                    hc2Var.n8 = true;
                    hc2Var.wb.setState(new int[]{16842919, 16842910});
                    return;
                }
                return;
            case 5:
                hc2Var.wb.setState(new int[0]);
                hc2Var.invalidate();
                return;
            case 6:
                hc2Var.invalidate();
                return;
            case 7:
                hc2Var.V5 = false;
                hc2Var.getMessageObject().N0 = true;
                x77 x77Var = hc2Var.w3;
                if (x77Var != null) {
                    ArrayList arrayList = x77Var.f;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((w77) obj).y.clear();
                    }
                }
                x77 x77Var2 = hc2Var.s3;
                if (x77Var2 != null) {
                    ArrayList arrayList2 = x77Var2.f;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((w77) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = hc2Var.W5.C2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((w77) obj3).y.clear();
                        }
                    }
                }
                hc2Var.invalidate();
                return;
            case 8:
                hc2Var.getMessageObject().C.N0 = true;
                hc2Var.Gc.clear();
                hc2Var.invalidate();
                return;
            case 9:
                ac2 ac2Var2 = hc2Var.Eb;
                if (ac2Var2 != null) {
                    ac2Var2.E0(hc2Var, false);
                    return;
                }
                return;
            case 10:
                hc2Var.wb.setState(new int[0]);
                hc2Var.invalidate();
                return;
            case 11:
                hc2Var.post(new pb2(hc2Var, (byte) 7));
                return;
            case 12:
                ac2 ac2Var3 = hc2Var.Eb;
                if (ac2Var3 != null) {
                    ac2Var3.Z0(hc2Var);
                    return;
                }
                return;
            case 13:
                int i3 = l69.v;
                if (hc2Var != null) {
                    hc2Var.invalidate();
                }
                if (hc2Var.getParent() instanceof View) {
                    ((View) hc2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                int i4 = l69.v;
                if (hc2Var != null) {
                    hc2Var.invalidate();
                }
                if (hc2Var.getParent() instanceof View) {
                    ((View) hc2Var.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
