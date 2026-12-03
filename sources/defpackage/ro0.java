package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class ro0 implements qic {
    public final byte a;
    public final yo0 b;

    public ro0(yo0 yo0Var, byte b) {
        this.a = b;
        this.b = yo0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yo0 yo0Var = this.b;
        switch (b) {
            case 0:
                Void r6 = (Void) obj;
                yo0Var.dismiss();
                pl.f3(new po0(yo0Var, (byte) 2), 220L);
                return;
            case 1:
                yo0Var.h2.b(false);
                wn0.j(yo0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 2:
                yo0Var.e2 = yo0Var.P1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                yo0Var.a1(true, true);
                yo0Var.Z0(true);
                return;
            case 3:
                Void r62 = (Void) obj;
                yo0Var.dismiss();
                pl.f3(new po0(yo0Var, (byte) 1), 220L);
                return;
            case 4:
                yo0Var.h2.b(false);
                wn0.j(yo0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 5:
                ArrayList arrayList = yo0Var.W1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                yo0Var.a1(true, true);
                return;
            default:
                yo0Var.h2.b(false);
                wn0.j(yo0Var.getContext(), (TLRPC.TL_error) obj);
                return;
        }
    }
}
