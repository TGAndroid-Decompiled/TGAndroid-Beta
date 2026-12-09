package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class bp0 implements glc {
    public final byte a;
    public final ip0 b;

    public bp0(ip0 ip0Var, byte b) {
        this.a = b;
        this.b = ip0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ip0 ip0Var = this.b;
        switch (b) {
            case 0:
                Void r6 = (Void) obj;
                ip0Var.dismiss();
                bm.g3(new zo0(ip0Var, (byte) 2), 220L);
                return;
            case 1:
                ip0Var.h2.b(false);
                go0.j(ip0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 2:
                ip0Var.e2 = ip0Var.P1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                ip0Var.a1(true, true);
                ip0Var.Z0(true);
                return;
            case 3:
                Void r62 = (Void) obj;
                ip0Var.dismiss();
                bm.g3(new zo0(ip0Var, (byte) 1), 220L);
                return;
            case 4:
                ip0Var.h2.b(false);
                go0.j(ip0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 5:
                ArrayList arrayList = ip0Var.W1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                ip0Var.a1(true, true);
                return;
            default:
                ip0Var.h2.b(false);
                go0.j(ip0Var.getContext(), (TLRPC.TL_error) obj);
                return;
        }
    }
}
