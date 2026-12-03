package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gja implements pn3 {
    public final zja a;

    public gja(zja zjaVar) {
        this.a = zjaVar;
    }

    @Override
    public final void a(bm6 bm6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((qn3) arrayList.get(i)).a;
            if ((tLObject instanceof TLRPC.Chat) && !oe2.B((TLRPC.Chat) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        zja zjaVar = this.a;
        zjaVar.v2 = arrayList;
        for (int i2 = 0; i2 < zjaVar.v2.size(); i2++) {
            qn3 qn3Var = (qn3) zjaVar.v2.get(i2);
            TLObject tLObject2 = qn3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                ah7.s1(zjaVar.a).j4((TLRPC.User) qn3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                ah7.s1(zjaVar.a).b4((TLRPC.Chat) qn3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                ah7.s1(zjaVar.a).g4((TLRPC.EncryptedChat) qn3Var.a, true);
            }
        }
        zjaVar.D1.f();
    }
}
