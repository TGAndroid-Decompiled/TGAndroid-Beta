package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class iwa implements wr3 {
    public final bxa a;

    public iwa(bxa bxaVar) {
        this.a = bxaVar;
    }

    @Override
    public final void a(fv6 fv6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((xr3) arrayList.get(i)).a;
            if ((tLObject instanceof TLRPC.Chat) && !yg2.B((TLRPC.Chat) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        bxa bxaVar = this.a;
        bxaVar.y2 = arrayList;
        for (int i2 = 0; i2 < bxaVar.y2.size(); i2++) {
            xr3 xr3Var = (xr3) bxaVar.y2.get(i2);
            TLObject tLObject2 = xr3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                kq7.w1(bxaVar.a).p4((TLRPC.User) xr3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                kq7.w1(bxaVar.a).h4((TLRPC.Chat) xr3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                kq7.w1(bxaVar.a).m4((TLRPC.EncryptedChat) xr3Var.a, true);
            }
        }
        bxaVar.G1.f();
    }
}
