package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class cp0 implements qmc {
    public final byte a;
    public final jp0 b;

    public cp0(jp0 jp0Var, byte b) {
        this.a = b;
        this.b = jp0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        jp0 jp0Var = this.b;
        switch (b) {
            case 0:
                Void r6 = (Void) obj;
                jp0Var.dismiss();
                bm.g3(new ap0(jp0Var, (byte) 2), 220L);
                return;
            case 1:
                jp0Var.h2.b(false);
                ho0.j(jp0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 2:
                jp0Var.e2 = jp0Var.P1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                jp0Var.a1(true, true);
                jp0Var.Z0(true);
                return;
            case 3:
                Void r62 = (Void) obj;
                jp0Var.dismiss();
                bm.g3(new ap0(jp0Var, (byte) 1), 220L);
                return;
            case 4:
                jp0Var.h2.b(false);
                ho0.j(jp0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 5:
                ArrayList arrayList = jp0Var.W1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                jp0Var.a1(true, true);
                return;
            default:
                jp0Var.h2.b(false);
                ho0.j(jp0Var.getContext(), (TLRPC.TL_error) obj);
                return;
        }
    }
}
