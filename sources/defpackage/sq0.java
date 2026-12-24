package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class sq0 implements kyc {
    public final byte a;
    public final zq0 b;

    public sq0(zq0 zq0Var, byte b) {
        this.a = b;
        this.b = zq0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        zq0 zq0Var = this.b;
        switch (b) {
            case 0:
                Void r6 = (Void) obj;
                zq0Var.dismiss();
                cn.h3(new qq0(zq0Var, (byte) 2), 220L);
                return;
            case 1:
                zq0Var.k2.b(false);
                xp0.j(zq0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 2:
                zq0Var.h2 = zq0Var.S1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                zq0Var.b1(true, true);
                zq0Var.a1(true);
                return;
            case 3:
                Void r62 = (Void) obj;
                zq0Var.dismiss();
                cn.h3(new qq0(zq0Var, (byte) 1), 220L);
                return;
            case 4:
                zq0Var.k2.b(false);
                xp0.j(zq0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 5:
                ArrayList arrayList = zq0Var.Z1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                zq0Var.b1(true, true);
                return;
            default:
                zq0Var.k2.b(false);
                xp0.j(zq0Var.getContext(), (TLRPC.TL_error) obj);
                return;
        }
    }
}
