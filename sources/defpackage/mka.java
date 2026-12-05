package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mka implements on3 {
    public final fla a;

    public mka(fla flaVar) {
        this.a = flaVar;
    }

    @Override
    public final void a(lm6 lm6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((pn3) arrayList.get(i)).a;
            if ((tLObject instanceof TLRPC.Chat) && !ne2.B((TLRPC.Chat) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        fla flaVar = this.a;
        flaVar.v2 = arrayList;
        for (int i2 = 0; i2 < flaVar.v2.size(); i2++) {
            pn3 pn3Var = (pn3) flaVar.v2.get(i2);
            TLObject tLObject2 = pn3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                kh7.s1(flaVar.a).j4((TLRPC.User) pn3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                kh7.s1(flaVar.a).b4((TLRPC.Chat) pn3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                kh7.s1(flaVar.a).g4((TLRPC.EncryptedChat) pn3Var.a, true);
            }
        }
        flaVar.D1.f();
    }
}
