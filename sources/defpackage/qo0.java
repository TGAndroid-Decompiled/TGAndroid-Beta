package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class qo0 implements pic {
    public final byte a;
    public final xo0 b;

    public qo0(xo0 xo0Var, byte b) {
        this.a = b;
        this.b = xo0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        xo0 xo0Var = this.b;
        switch (b) {
            case 0:
                Void r6 = (Void) obj;
                xo0Var.dismiss();
                ol.e3(new oo0(xo0Var, (byte) 2), 220L);
                return;
            case 1:
                xo0Var.h2.b(false);
                vn0.j(xo0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 2:
                xo0Var.e2 = xo0Var.P1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                xo0Var.a1(true, true);
                xo0Var.Z0(true);
                return;
            case 3:
                Void r62 = (Void) obj;
                xo0Var.dismiss();
                ol.e3(new oo0(xo0Var, (byte) 1), 220L);
                return;
            case 4:
                xo0Var.h2.b(false);
                vn0.j(xo0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 5:
                ArrayList arrayList = xo0Var.W1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                xo0Var.a1(true, true);
                return;
            default:
                xo0Var.h2.b(false);
                vn0.j(xo0Var.getContext(), (TLRPC.TL_error) obj);
                return;
        }
    }
}
