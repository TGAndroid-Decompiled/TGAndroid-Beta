package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class lf2 implements Runnable {
    public final byte a;
    public final dg2 b;

    public lf2(dg2 dg2Var, byte b) {
        this.a = b;
        this.b = dg2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        dg2 dg2Var = this.b;
        switch (b) {
            case 0:
                dg2Var.y2();
                return;
            case 1:
                if (dg2Var.A4.a <= 0) {
                    boolean z = dg2Var.R.p;
                    return;
                }
                return;
            case 2:
                dg2Var.w3();
                return;
            case 3:
                ap8 ap8Var = dg2Var.w;
                ap8Var.K(dg2Var.wc);
                ap8Var.K(dg2Var.xc);
                dg2Var.w3();
                qh7 qh7Var = dg2Var.W5;
                if (qh7Var != null) {
                    qh7Var.o0(null);
                    qh7 qh7Var2 = dg2Var.W5;
                    if (qh7Var2.z != null) {
                        qh7Var2.z = null;
                        qh7Var2.l0();
                    }
                    wf2 wf2Var = dg2Var.rb;
                    if (wf2Var != null) {
                        wf2Var.z0(dg2Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (dg2Var.m8 && !dg2Var.n8 && dg2Var.o8) {
                    dg2Var.n8 = true;
                    dg2Var.jb.setState(new int[]{16842919, 16842910});
                    return;
                }
                return;
            case 5:
                dg2Var.jb.setState(new int[0]);
                dg2Var.invalidate();
                return;
            case 6:
                dg2Var.invalidate();
                return;
            case 7:
                dg2Var.V5 = false;
                dg2Var.getMessageObject().N0 = true;
                oh7 oh7Var = dg2Var.w3;
                if (oh7Var != null) {
                    ArrayList arrayList = oh7Var.f;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((nh7) obj).y.clear();
                    }
                }
                oh7 oh7Var2 = dg2Var.s3;
                if (oh7Var2 != null) {
                    ArrayList arrayList2 = oh7Var2.f;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((nh7) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = dg2Var.W5.C2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((nh7) obj3).y.clear();
                        }
                    }
                }
                dg2Var.invalidate();
                return;
            case 8:
                dg2Var.getMessageObject().C.N0 = true;
                dg2Var.sc.clear();
                dg2Var.invalidate();
                return;
            case 9:
                wf2 wf2Var2 = dg2Var.rb;
                if (wf2Var2 != null) {
                    wf2Var2.z0(dg2Var, false);
                    return;
                }
                return;
            case 10:
                dg2Var.jb.setState(new int[0]);
                dg2Var.invalidate();
                return;
            case 11:
                dg2Var.post(new lf2(dg2Var, (byte) 7));
                return;
            case 12:
                wf2 wf2Var3 = dg2Var.rb;
                if (wf2Var3 != null) {
                    wf2Var3.W0(dg2Var);
                    return;
                }
                return;
            case 13:
                int i3 = gi9.v;
                if (dg2Var != null) {
                    dg2Var.invalidate();
                }
                if (dg2Var.getParent() instanceof View) {
                    ((View) dg2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                int i4 = gi9.v;
                if (dg2Var != null) {
                    dg2Var.invalidate();
                }
                if (dg2Var.getParent() instanceof View) {
                    ((View) dg2Var.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
