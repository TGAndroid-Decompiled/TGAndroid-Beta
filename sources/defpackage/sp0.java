package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class sp0 implements yvc {
    public final byte a;
    public final zp0 b;

    public sp0(zp0 zp0Var, byte b) {
        this.a = b;
        this.b = zp0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        zp0 zp0Var = this.b;
        switch (b) {
            case 0:
                Void r6 = (Void) obj;
                zp0Var.dismiss();
                cm.g3(new qp0(zp0Var, (byte) 2), 220L);
                return;
            case 1:
                zp0Var.k2.b(false);
                xo0.j(zp0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 2:
                zp0Var.h2 = zp0Var.S1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                zp0Var.a1(true, true);
                zp0Var.Z0(true);
                return;
            case 3:
                Void r62 = (Void) obj;
                zp0Var.dismiss();
                cm.g3(new qp0(zp0Var, (byte) 1), 220L);
                return;
            case 4:
                zp0Var.k2.b(false);
                xo0.j(zp0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 5:
                ArrayList arrayList = zp0Var.Z1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                zp0Var.a1(true, true);
                return;
            default:
                zp0Var.k2.b(false);
                xo0.j(zp0Var.getContext(), (TLRPC.TL_error) obj);
                return;
        }
    }
}
