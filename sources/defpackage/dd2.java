package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class dd2 implements Runnable {
    public final byte a;
    public final td2 b;

    public dd2(td2 td2Var, byte b) {
        this.a = b;
        this.b = td2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        td2 td2Var = this.b;
        switch (b) {
            case 0:
                td2Var.t2();
                return;
            case 1:
                if (td2Var.w4.a <= 0) {
                    boolean z = td2Var.N.p;
                    return;
                }
                return;
            case 2:
                om2 om2Var = td2Var.w;
                om2Var.a(td2Var.mc);
                om2Var.a(td2Var.nc);
                td2Var.l3();
                ca7 ca7Var = td2Var.S5;
                if (ca7Var != null) {
                    ca7Var.n0(null);
                    ca7 ca7Var2 = td2Var.S5;
                    if (ca7Var2.z != null) {
                        ca7Var2.z = null;
                        ca7Var2.k0();
                    }
                    nd2 nd2Var = td2Var.hb;
                    if (nd2Var != null) {
                        nd2Var.A0(td2Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                if (td2Var.g8 && !td2Var.h8 && td2Var.i8) {
                    td2Var.h8 = true;
                    td2Var.Za.setState(new int[]{16842919, 16842910});
                    return;
                }
                return;
            case 4:
                td2Var.Za.setState(new int[0]);
                td2Var.invalidate();
                return;
            case 5:
                td2Var.R5 = false;
                td2Var.getMessageObject().N0 = true;
                aa7 aa7Var = td2Var.s3;
                if (aa7Var != null) {
                    ArrayList arrayList = aa7Var.f;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((z97) obj).y.clear();
                    }
                }
                aa7 aa7Var2 = td2Var.o3;
                if (aa7Var2 != null) {
                    ArrayList arrayList2 = aa7Var2.f;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((z97) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = td2Var.S5.B2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((z97) obj3).y.clear();
                        }
                    }
                }
                td2Var.invalidate();
                return;
            case 6:
                td2Var.getMessageObject().C.N0 = true;
                td2Var.ic.clear();
                td2Var.invalidate();
                return;
            case 7:
                nd2 nd2Var2 = td2Var.hb;
                if (nd2Var2 != null) {
                    nd2Var2.A0(td2Var, false);
                    return;
                }
                return;
            case 8:
                td2Var.Za.setState(new int[0]);
                td2Var.invalidate();
                return;
            case 9:
                td2Var.post(new dd2(td2Var, (byte) 5));
                return;
            case 10:
                nd2 nd2Var3 = td2Var.hb;
                if (nd2Var3 != null) {
                    nd2Var3.d1(td2Var);
                    return;
                }
                return;
            case 11:
                td2Var.l3();
                return;
            case 12:
                int i3 = k99.v;
                if (td2Var != null) {
                    td2Var.invalidate();
                }
                if (td2Var.getParent() instanceof View) {
                    ((View) td2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                int i4 = k99.v;
                if (td2Var != null) {
                    td2Var.invalidate();
                }
                if (td2Var.getParent() instanceof View) {
                    ((View) td2Var.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
