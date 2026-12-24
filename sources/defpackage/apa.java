package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class apa implements ko3 {
    public final tpa a;

    public apa(tpa tpaVar) {
        this.a = tpaVar;
    }

    @Override
    public final void a(kp6 kp6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((lo3) arrayList.get(i)).a;
            if ((tLObject instanceof TLRPC.Chat) && !bf2.B((TLRPC.Chat) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        tpa tpaVar = this.a;
        tpaVar.v2 = arrayList;
        for (int i2 = 0; i2 < tpaVar.v2.size(); i2++) {
            lo3 lo3Var = (lo3) tpaVar.v2.get(i2);
            TLObject tLObject2 = lo3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                pk7.u1(tpaVar.a).l4((TLRPC.User) lo3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                pk7.u1(tpaVar.a).d4((TLRPC.Chat) lo3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                pk7.u1(tpaVar.a).i4((TLRPC.EncryptedChat) lo3Var.a, true);
            }
        }
        tpaVar.D1.f();
    }
}
