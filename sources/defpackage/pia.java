package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pia implements wm3 {
    public final ija a;

    public pia(ija ijaVar) {
        this.a = ijaVar;
    }

    @Override
    public final void a(gl6 gl6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((xm3) arrayList.get(i)).a;
            if ((tLObject instanceof TLRPC.Chat) && !ae2.B((TLRPC.Chat) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        ija ijaVar = this.a;
        ijaVar.v2 = arrayList;
        for (int i2 = 0; i2 < ijaVar.v2.size(); i2++) {
            xm3 xm3Var = (xm3) ijaVar.v2.get(i2);
            TLObject tLObject2 = xm3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                fg7.s1(ijaVar.a).i4((TLRPC.User) xm3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                fg7.s1(ijaVar.a).a4((TLRPC.Chat) xm3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                fg7.s1(ijaVar.a).f4((TLRPC.EncryptedChat) xm3Var.a, true);
            }
        }
        ijaVar.D1.f();
    }
}
