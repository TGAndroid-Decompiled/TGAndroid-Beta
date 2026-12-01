package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class eo0 implements vhc {
    public final byte a;
    public final lo0 b;

    public eo0(lo0 lo0Var, byte b) {
        this.a = b;
        this.b = lo0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        lo0 lo0Var = this.b;
        switch (b) {
            case 0:
                Void r6 = (Void) obj;
                lo0Var.dismiss();
                gl.e3(new co0(lo0Var, (byte) 2), 220L);
                return;
            case 1:
                lo0Var.h2.b(false);
                jn0.j(lo0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 2:
                lo0Var.e2 = lo0Var.P1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                lo0Var.a1(true, true);
                lo0Var.Z0(true);
                return;
            case 3:
                Void r62 = (Void) obj;
                lo0Var.dismiss();
                gl.e3(new co0(lo0Var, (byte) 1), 220L);
                return;
            case 4:
                lo0Var.h2.b(false);
                jn0.j(lo0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 5:
                ArrayList arrayList = lo0Var.W1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                lo0Var.a1(true, true);
                return;
            default:
                lo0Var.h2.b(false);
                jn0.j(lo0Var.getContext(), (TLRPC.TL_error) obj);
                return;
        }
    }
}
