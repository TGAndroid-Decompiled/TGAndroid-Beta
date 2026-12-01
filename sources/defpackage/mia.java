package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mia implements vm3 {
    public final fja a;

    public mia(fja fjaVar) {
        this.a = fjaVar;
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
        fja fjaVar = this.a;
        fjaVar.v2 = arrayList;
        for (int i2 = 0; i2 < fjaVar.v2.size(); i2++) {
            wm3 wm3Var = (wm3) fjaVar.v2.get(i2);
            TLObject tLObject2 = wm3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                fg7.s1(fjaVar.a).i4((TLRPC.User) wm3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                fg7.s1(fjaVar.a).a4((TLRPC.Chat) wm3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                fg7.s1(fjaVar.a).f4((TLRPC.EncryptedChat) wm3Var.a, true);
            }
        }
        fjaVar.D1.f();
    }
}
