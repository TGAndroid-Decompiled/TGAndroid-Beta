package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fja implements on3 {
    public final yja a;

    public fja(yja yjaVar) {
        this.a = yjaVar;
    }

    @Override
    public final void a(zl6 zl6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((pn3) arrayList.get(i)).a;
            if ((tLObject instanceof TLRPC.Chat) && !ne2.B((TLRPC.Chat) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        yja yjaVar = this.a;
        yjaVar.v2 = arrayList;
        for (int i2 = 0; i2 < yjaVar.v2.size(); i2++) {
            pn3 pn3Var = (pn3) yjaVar.v2.get(i2);
            TLObject tLObject2 = pn3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                yg7.s1(yjaVar.a).h4((TLRPC.User) pn3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                yg7.s1(yjaVar.a).Z3((TLRPC.Chat) pn3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                yg7.s1(yjaVar.a).e4((TLRPC.EncryptedChat) pn3Var.a, true);
            }
        }
        yjaVar.D1.f();
    }
}
