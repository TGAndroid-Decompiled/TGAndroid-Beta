package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class oq0 implements qhe {
    public final byte a;
    public final vq0 b;

    public oq0(vq0 vq0Var, byte b) {
        this.a = b;
        this.b = vq0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        vq0 vq0Var = this.b;
        switch (b) {
            case 0:
                Void r6 = (Void) obj;
                vq0Var.dismiss();
                an.i3(new mq0(vq0Var, (byte) 2), 220L);
                return;
            case 1:
                vq0Var.k2.b(false);
                tp0.j(vq0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 2:
                vq0Var.h2 = vq0Var.S1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                vq0Var.b1(true, true);
                vq0Var.a1(true);
                return;
            case 3:
                Void r62 = (Void) obj;
                vq0Var.dismiss();
                an.i3(new mq0(vq0Var, (byte) 1), 220L);
                return;
            case 4:
                vq0Var.k2.b(false);
                tp0.j(vq0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 5:
                ArrayList arrayList = vq0Var.Z1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                vq0Var.b1(true, true);
                return;
            default:
                vq0Var.k2.b(false);
                tp0.j(vq0Var.getContext(), (TLRPC.TL_error) obj);
                return;
        }
    }
}
