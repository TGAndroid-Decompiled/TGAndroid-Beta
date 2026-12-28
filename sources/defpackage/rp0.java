package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class rp0 implements d8f {
    public final byte a;
    public final yp0 b;

    public rp0(yp0 yp0Var, byte b) {
        this.a = b;
        this.b = yp0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yp0 yp0Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = yp0Var.Z1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                yp0Var.b1(true, true);
                return;
            case 1:
                Void r6 = (Void) obj;
                yp0Var.dismiss();
                nm.i3(new pp0(yp0Var, (byte) 2), 220L);
                return;
            case 2:
                yp0Var.k2.b(false);
                xo0.j(yp0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 3:
                yp0Var.h2 = yp0Var.S1.indexOf(Integer.valueOf(((ckc) obj).users));
                yp0Var.b1(true, true);
                yp0Var.a1(true);
                return;
            case 4:
                Void r62 = (Void) obj;
                yp0Var.dismiss();
                nm.i3(new pp0(yp0Var, (byte) 1), 220L);
                return;
            case 5:
                yp0Var.k2.b(false);
                xo0.j(yp0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            default:
                yp0Var.k2.b(false);
                xo0.j(yp0Var.getContext(), (TLRPC.TL_error) obj);
                return;
        }
    }
}
