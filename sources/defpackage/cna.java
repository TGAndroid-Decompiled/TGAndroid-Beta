package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cna implements jo3 {
    public final wna a;

    public cna(wna wnaVar) {
        this.a = wnaVar;
    }

    @Override
    public final void a(wo6 wo6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((ko3) arrayList.get(i)).a;
            if ((tLObject instanceof TLRPC.Chat) && !bf2.B((TLRPC.Chat) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        wna wnaVar = this.a;
        wnaVar.v2 = arrayList;
        for (int i2 = 0; i2 < wnaVar.v2.size(); i2++) {
            ko3 ko3Var = (ko3) wnaVar.v2.get(i2);
            TLObject tLObject2 = ko3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                oj7.s1(wnaVar.a).j4((TLRPC.User) ko3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                oj7.s1(wnaVar.a).b4((TLRPC.Chat) ko3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                oj7.s1(wnaVar.a).g4((TLRPC.EncryptedChat) ko3Var.a, true);
            }
        }
        wnaVar.D1.f();
    }
}
