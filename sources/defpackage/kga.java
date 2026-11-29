package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kga implements ym3 {
    public final dha a;

    public kga(dha dhaVar) {
        this.a = dhaVar;
    }

    @Override
    public final void a(zj6 zj6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((zm3) arrayList.get(i)).a;
            if ((tLObject instanceof TLRPC.Chat) && !de2.B((TLRPC.Chat) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        dha dhaVar = this.a;
        dhaVar.z2 = arrayList;
        for (int i2 = 0; i2 < dhaVar.z2.size(); i2++) {
            zm3 zm3Var = (zm3) dhaVar.z2.get(i2);
            TLObject tLObject2 = zm3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                ye7.t1(dhaVar.a).j4((TLRPC.User) zm3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                ye7.t1(dhaVar.a).b4((TLRPC.Chat) zm3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                ye7.t1(dhaVar.a).g4((TLRPC.EncryptedChat) zm3Var.a, true);
            }
        }
        dhaVar.H1.f();
    }
}
