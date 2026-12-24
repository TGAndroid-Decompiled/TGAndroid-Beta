package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class mf2 implements Runnable {
    public final byte a;
    public final eg2 b;

    public mf2(eg2 eg2Var, byte b) {
        this.a = b;
        this.b = eg2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        eg2 eg2Var = this.b;
        switch (b) {
            case 0:
                eg2Var.y2();
                return;
            case 1:
                if (eg2Var.A4.a <= 0) {
                    boolean z = eg2Var.R.p;
                    return;
                }
                return;
            case 2:
                eg2Var.w3();
                return;
            case 3:
                zp8 zp8Var = eg2Var.w;
                zp8Var.K(eg2Var.wc);
                zp8Var.K(eg2Var.xc);
                eg2Var.w3();
                fi7 fi7Var = eg2Var.W5;
                if (fi7Var != null) {
                    fi7Var.o0(null);
                    fi7 fi7Var2 = eg2Var.W5;
                    if (fi7Var2.z != null) {
                        fi7Var2.z = null;
                        fi7Var2.l0();
                    }
                    xf2 xf2Var = eg2Var.rb;
                    if (xf2Var != null) {
                        xf2Var.A0(eg2Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (eg2Var.m8 && !eg2Var.n8 && eg2Var.o8) {
                    eg2Var.n8 = true;
                    eg2Var.jb.setState(new int[]{16842919, 16842910});
                    return;
                }
                return;
            case 5:
                eg2Var.jb.setState(new int[0]);
                eg2Var.invalidate();
                return;
            case 6:
                eg2Var.invalidate();
                return;
            case 7:
                eg2Var.V5 = false;
                eg2Var.getMessageObject().N0 = true;
                di7 di7Var = eg2Var.w3;
                if (di7Var != null) {
                    ArrayList arrayList = di7Var.f;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((ci7) obj).y.clear();
                    }
                }
                di7 di7Var2 = eg2Var.s3;
                if (di7Var2 != null) {
                    ArrayList arrayList2 = di7Var2.f;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((ci7) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = eg2Var.W5.C2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((ci7) obj3).y.clear();
                        }
                    }
                }
                eg2Var.invalidate();
                return;
            case 8:
                eg2Var.getMessageObject().C.N0 = true;
                eg2Var.sc.clear();
                eg2Var.invalidate();
                return;
            case 9:
                xf2 xf2Var2 = eg2Var.rb;
                if (xf2Var2 != null) {
                    xf2Var2.A0(eg2Var, false);
                    return;
                }
                return;
            case 10:
                eg2Var.jb.setState(new int[0]);
                eg2Var.invalidate();
                return;
            case 11:
                eg2Var.post(new mf2(eg2Var, (byte) 7));
                return;
            case 12:
                xf2 xf2Var3 = eg2Var.rb;
                if (xf2Var3 != null) {
                    xf2Var3.X0(eg2Var);
                    return;
                }
                return;
            case 13:
                int i3 = gj9.v;
                if (eg2Var != null) {
                    eg2Var.invalidate();
                }
                if (eg2Var.getParent() instanceof View) {
                    ((View) eg2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                int i4 = gj9.v;
                if (eg2Var != null) {
                    eg2Var.invalidate();
                }
                if (eg2Var.getParent() instanceof View) {
                    ((View) eg2Var.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
