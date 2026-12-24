package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class ap0 implements cqc {
    public final byte a;
    public final hp0 b;

    public ap0(hp0 hp0Var, byte b) {
        this.a = b;
        this.b = hp0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        hp0 hp0Var = this.b;
        switch (b) {
            case 0:
                Void r6 = (Void) obj;
                hp0Var.dismiss();
                bm.h3(new yo0(hp0Var, (byte) 2), 220L);
                return;
            case 1:
                hp0Var.h2.b(false);
                fo0.j(hp0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 2:
                hp0Var.e2 = hp0Var.P1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                hp0Var.b1(true, true);
                hp0Var.a1(true);
                return;
            case 3:
                Void r62 = (Void) obj;
                hp0Var.dismiss();
                bm.h3(new yo0(hp0Var, (byte) 1), 220L);
                return;
            case 4:
                hp0Var.h2.b(false);
                fo0.j(hp0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 5:
                ArrayList arrayList = hp0Var.W1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                hp0Var.b1(true, true);
                return;
            default:
                hp0Var.h2.b(false);
                fo0.j(hp0Var.getContext(), (TLRPC.TL_error) obj);
                return;
        }
    }
}
