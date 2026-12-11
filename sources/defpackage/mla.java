package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mla implements wn3 {
    public final gma a;

    public mla(gma gmaVar) {
        this.a = gmaVar;
    }

    @Override
    public final void a(vn6 vn6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((xn3) arrayList.get(i)).a;
            if ((tLObject instanceof TLRPC.Chat) && !ve2.B((TLRPC.Chat) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        gma gmaVar = this.a;
        gmaVar.v2 = arrayList;
        for (int i2 = 0; i2 < gmaVar.v2.size(); i2++) {
            xn3 xn3Var = (xn3) gmaVar.v2.get(i2);
            TLObject tLObject2 = xn3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                li7.s1(gmaVar.a).j4((TLRPC.User) xn3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                li7.s1(gmaVar.a).b4((TLRPC.Chat) xn3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                li7.s1(gmaVar.a).g4((TLRPC.EncryptedChat) xn3Var.a, true);
            }
        }
        gmaVar.D1.f();
    }
}
