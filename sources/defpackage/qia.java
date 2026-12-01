package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qia implements vm3 {
    public final jja a;

    public qia(jja jjaVar) {
        this.a = jjaVar;
    }

    @Override
    public final void a(fl6 fl6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((wm3) arrayList.get(i)).a;
            if ((tLObject instanceof TLRPC.Chat) && !ae2.B((TLRPC.Chat) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        jja jjaVar = this.a;
        jjaVar.v2 = arrayList;
        for (int i2 = 0; i2 < jjaVar.v2.size(); i2++) {
            wm3 wm3Var = (wm3) jjaVar.v2.get(i2);
            TLObject tLObject2 = wm3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                fg7.s1(jjaVar.a).i4((TLRPC.User) wm3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                fg7.s1(jjaVar.a).a4((TLRPC.Chat) wm3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                fg7.s1(jjaVar.a).f4((TLRPC.EncryptedChat) wm3Var.a, true);
            }
        }
        jjaVar.D1.f();
    }
}
