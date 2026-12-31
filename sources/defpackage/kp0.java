package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class kp0 implements yjf {
    public final byte a;
    public final rp0 b;

    public kp0(rp0 rp0Var, byte b) {
        this.a = b;
        this.b = rp0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        rp0 rp0Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = rp0Var.Z1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                rp0Var.b1(true, true);
                return;
            case 1:
                Void r6 = (Void) obj;
                rp0Var.dismiss();
                pm.i3(new ip0(rp0Var, (byte) 2), 220L);
                return;
            case 2:
                rp0Var.k2.b(false);
                x3h.j(rp0Var.getContext(), (jxb) obj);
                return;
            case 3:
                rp0Var.h2 = rp0Var.S1.indexOf(Integer.valueOf(((qpc) obj).users));
                rp0Var.b1(true, true);
                rp0Var.a1(true);
                return;
            case 4:
                Void r62 = (Void) obj;
                rp0Var.dismiss();
                pm.i3(new ip0(rp0Var, (byte) 1), 220L);
                return;
            case 5:
                rp0Var.k2.b(false);
                x3h.j(rp0Var.getContext(), (jxb) obj);
                return;
            default:
                rp0Var.k2.b(false);
                x3h.j(rp0Var.getContext(), (jxb) obj);
                return;
        }
    }
}
