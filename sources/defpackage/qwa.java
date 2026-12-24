package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qwa implements cs3 {
    public final jxa a;

    public qwa(jxa jxaVar) {
        this.a = jxaVar;
    }

    @Override
    public final void a(mv6 mv6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((ds3) arrayList.get(i)).a;
            if ((tLObject instanceof TLRPC.Chat) && !hh2.B((TLRPC.Chat) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        jxa jxaVar = this.a;
        jxaVar.y2 = arrayList;
        for (int i2 = 0; i2 < jxaVar.y2.size(); i2++) {
            ds3 ds3Var = (ds3) jxaVar.y2.get(i2);
            TLObject tLObject2 = ds3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                pq7.v1(jxaVar.a).n4((TLRPC.User) ds3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                pq7.v1(jxaVar.a).f4((TLRPC.Chat) ds3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                pq7.v1(jxaVar.a).k4((TLRPC.EncryptedChat) ds3Var.a, true);
            }
        }
        jxaVar.G1.f();
    }
}
