package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tla implements xn3 {
    public final nma a;

    public tla(nma nmaVar) {
        this.a = nmaVar;
    }

    @Override
    public final void a(wn6 wn6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((yn3) arrayList.get(i)).a;
            if ((tLObject instanceof TLRPC.Chat) && !we2.B((TLRPC.Chat) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        nma nmaVar = this.a;
        nmaVar.v2 = arrayList;
        for (int i2 = 0; i2 < nmaVar.v2.size(); i2++) {
            yn3 yn3Var = (yn3) nmaVar.v2.get(i2);
            TLObject tLObject2 = yn3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                xi7.s1(nmaVar.a).j4((TLRPC.User) yn3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                xi7.s1(nmaVar.a).b4((TLRPC.Chat) yn3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                xi7.s1(nmaVar.a).g4((TLRPC.EncryptedChat) yn3Var.a, true);
            }
        }
        nmaVar.D1.f();
    }
}
