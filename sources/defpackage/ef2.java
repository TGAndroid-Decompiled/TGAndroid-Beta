package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class ef2 implements Runnable {
    public final byte a;
    public final wf2 b;

    public ef2(wf2 wf2Var, byte b) {
        this.a = b;
        this.b = wf2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        wf2 wf2Var = this.b;
        switch (b) {
            case 0:
                wf2Var.z2();
                return;
            case 1:
                if (wf2Var.A4.a <= 0) {
                    boolean z = wf2Var.R.p;
                    return;
                }
                return;
            case 2:
                wf2Var.x3();
                return;
            case 3:
                e09 e09Var = wf2Var.w;
                e09Var.a(wf2Var.wc);
                e09Var.a(wf2Var.xc);
                wf2Var.x3();
                vh7 vh7Var = wf2Var.W5;
                if (vh7Var != null) {
                    vh7Var.o0(null);
                    vh7 vh7Var2 = wf2Var.W5;
                    if (vh7Var2.z != null) {
                        vh7Var2.z = null;
                        vh7Var2.l0();
                    }
                    pf2 pf2Var = wf2Var.rb;
                    if (pf2Var != null) {
                        pf2Var.B0(wf2Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (wf2Var.m8 && !wf2Var.n8 && wf2Var.o8) {
                    wf2Var.n8 = true;
                    wf2Var.jb.setState(new int[]{16842919, 16842910});
                    return;
                }
                return;
            case 5:
                wf2Var.jb.setState(new int[0]);
                wf2Var.invalidate();
                return;
            case 6:
                wf2Var.invalidate();
                return;
            case 7:
                wf2Var.V5 = false;
                wf2Var.getMessageObject().N0 = true;
                th7 th7Var = wf2Var.w3;
                if (th7Var != null) {
                    ArrayList arrayList = th7Var.f;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((sh7) obj).y.clear();
                    }
                }
                th7 th7Var2 = wf2Var.s3;
                if (th7Var2 != null) {
                    ArrayList arrayList2 = th7Var2.f;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((sh7) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = wf2Var.W5.C2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((sh7) obj3).y.clear();
                        }
                    }
                }
                wf2Var.invalidate();
                return;
            case 8:
                wf2Var.getMessageObject().C.N0 = true;
                wf2Var.sc.clear();
                wf2Var.invalidate();
                return;
            case 9:
                pf2 pf2Var2 = wf2Var.rb;
                if (pf2Var2 != null) {
                    pf2Var2.B0(wf2Var, false);
                    return;
                }
                return;
            case 10:
                wf2Var.jb.setState(new int[0]);
                wf2Var.invalidate();
                return;
            case 11:
                wf2Var.post(new ef2(wf2Var, (byte) 7));
                return;
            case 12:
                pf2 pf2Var3 = wf2Var.rb;
                if (pf2Var3 != null) {
                    pf2Var3.Z0(wf2Var);
                    return;
                }
                return;
            case 13:
                int i3 = bj9.v;
                if (wf2Var != null) {
                    wf2Var.invalidate();
                }
                if (wf2Var.getParent() instanceof View) {
                    ((View) wf2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                int i4 = bj9.v;
                if (wf2Var != null) {
                    wf2Var.invalidate();
                }
                if (wf2Var.getParent() instanceof View) {
                    ((View) wf2Var.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
