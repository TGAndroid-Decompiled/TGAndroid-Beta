package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jha implements gn3 {
    public final bia a;

    public jha(bia biaVar) {
        this.a = biaVar;
    }

    @Override
    public final void a(bm6 bm6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((hn3) arrayList.get(i)).a;
            if ((tLObject instanceof iqb) && !gd2.B((iqb) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        bia biaVar = this.a;
        biaVar.y2 = arrayList;
        for (int i2 = 0; i2 < biaVar.y2.size(); i2++) {
            hn3 hn3Var = (hn3) biaVar.y2.get(i2);
            TLObject tLObject2 = hn3Var.a;
            if (tLObject2 instanceof s8d) {
                gg7.w1(biaVar.a).n4((s8d) hn3Var.a, true, false);
            } else if (tLObject2 instanceof iqb) {
                gg7.w1(biaVar.a).f4(true, (iqb) hn3Var.a);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                gg7.w1(biaVar.a).k4((TLRPC.EncryptedChat) hn3Var.a, true);
            }
        }
        biaVar.G1.f();
    }
}
