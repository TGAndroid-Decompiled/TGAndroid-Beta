package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qva implements as3 {
    public final jwa a;

    public qva(jwa jwaVar) {
        this.a = jwaVar;
    }

    @Override
    public final void a(jv6 jv6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((bs3) arrayList.get(i)).a;
            if ((tLObject instanceof TLRPC.Chat) && !fh2.B((TLRPC.Chat) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        jwa jwaVar = this.a;
        jwaVar.y2 = arrayList;
        for (int i2 = 0; i2 < jwaVar.y2.size(); i2++) {
            bs3 bs3Var = (bs3) jwaVar.y2.get(i2);
            TLObject tLObject2 = bs3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                cq7.w1(jwaVar.a).o4((TLRPC.User) bs3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                cq7.w1(jwaVar.a).g4((TLRPC.Chat) bs3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                cq7.w1(jwaVar.a).l4((TLRPC.EncryptedChat) bs3Var.a, true);
            }
        }
        jwaVar.G1.f();
    }
}
