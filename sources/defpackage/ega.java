package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ega implements bm3 {
    public final xga a;

    public ega(xga xgaVar) {
        this.a = xgaVar;
    }

    @Override
    public final void a(ej6 ej6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((cm3) arrayList.get(i)).a;
            if ((tLObject instanceof TLRPC.Chat) && !fd2.B((TLRPC.Chat) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        xga xgaVar = this.a;
        xgaVar.z2 = arrayList;
        for (int i2 = 0; i2 < xgaVar.z2.size(); i2++) {
            cm3 cm3Var = (cm3) xgaVar.z2.get(i2);
            TLObject tLObject2 = cm3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                ce7.s1(xgaVar.a).i4((TLRPC.User) cm3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                ce7.s1(xgaVar.a).a4((TLRPC.Chat) cm3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                ce7.s1(xgaVar.a).f4((TLRPC.EncryptedChat) cm3Var.a, true);
            }
        }
        xgaVar.H1.f();
    }
}
