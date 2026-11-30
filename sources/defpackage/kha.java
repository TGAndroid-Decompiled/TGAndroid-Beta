package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kha implements dm3 {
    public final dia a;

    public kha(dia diaVar) {
        this.a = diaVar;
    }

    @Override
    public final void a(ik6 ik6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((em3) arrayList.get(i)).a;
            if ((tLObject instanceof TLRPC.Chat) && !gd2.B((TLRPC.Chat) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        dia diaVar = this.a;
        diaVar.z2 = arrayList;
        for (int i2 = 0; i2 < diaVar.z2.size(); i2++) {
            em3 em3Var = (em3) diaVar.z2.get(i2);
            TLObject tLObject2 = em3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                ef7.s1(diaVar.a).i4((TLRPC.User) em3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                ef7.s1(diaVar.a).a4((TLRPC.Chat) em3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                ef7.s1(diaVar.a).f4((TLRPC.EncryptedChat) em3Var.a, true);
            }
        }
        diaVar.H1.f();
    }
}
