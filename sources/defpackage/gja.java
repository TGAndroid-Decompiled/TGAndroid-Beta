package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gja implements on3 {
    public final zja a;

    public gja(zja zjaVar) {
        this.a = zjaVar;
    }

    @Override
    public final void a(am6 am6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((pn3) arrayList.get(i)).a;
            if ((tLObject instanceof TLRPC.Chat) && !ne2.B((TLRPC.Chat) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        zja zjaVar = this.a;
        zjaVar.v2 = arrayList;
        for (int i2 = 0; i2 < zjaVar.v2.size(); i2++) {
            pn3 pn3Var = (pn3) zjaVar.v2.get(i2);
            TLObject tLObject2 = pn3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                zg7.s1(zjaVar.a).h4((TLRPC.User) pn3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                zg7.s1(zjaVar.a).Z3((TLRPC.Chat) pn3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                zg7.s1(zjaVar.a).e4((TLRPC.EncryptedChat) pn3Var.a, true);
            }
        }
        zjaVar.D1.f();
    }
}
