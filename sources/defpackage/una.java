package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class una implements wo3 {
    public final noa a;

    public una(noa noaVar) {
        this.a = noaVar;
    }

    @Override
    public final void a(sp6 sp6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((xo3) arrayList.get(i)).a;
            if ((tLObject instanceof bxb) && !qe2.B((bxb) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        noa noaVar = this.a;
        noaVar.y2 = arrayList;
        for (int i2 = 0; i2 < noaVar.y2.size(); i2++) {
            xo3 xo3Var = (xo3) noaVar.y2.get(i2);
            TLObject tLObject2 = xo3Var.a;
            if (tLObject2 instanceof k2d) {
                mk7.w1(noaVar.a).n4((k2d) xo3Var.a, true, false);
            } else if (tLObject2 instanceof bxb) {
                mk7.w1(noaVar.a).f4((bxb) xo3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                mk7.w1(noaVar.a).k4((TLRPC.EncryptedChat) xo3Var.a, true);
            }
        }
        noaVar.G1.f();
    }
}
