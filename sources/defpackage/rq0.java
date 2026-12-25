package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class rq0 implements cxc {
    public final byte a;
    public final yq0 b;

    public rq0(yq0 yq0Var, byte b) {
        this.a = b;
        this.b = yq0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yq0 yq0Var = this.b;
        switch (b) {
            case 0:
                Void r6 = (Void) obj;
                yq0Var.dismiss();
                cn.h3(new pq0(yq0Var, (byte) 2), 220L);
                return;
            case 1:
                yq0Var.k2.b(false);
                wp0.j(yq0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 2:
                yq0Var.h2 = yq0Var.S1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                yq0Var.b1(true, true);
                yq0Var.a1(true);
                return;
            case 3:
                Void r62 = (Void) obj;
                yq0Var.dismiss();
                cn.h3(new pq0(yq0Var, (byte) 1), 220L);
                return;
            case 4:
                yq0Var.k2.b(false);
                wp0.j(yq0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 5:
                ArrayList arrayList = yq0Var.Z1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                yq0Var.b1(true, true);
                return;
            default:
                yq0Var.k2.b(false);
                wp0.j(yq0Var.getContext(), (TLRPC.TL_error) obj);
                return;
        }
    }
}
