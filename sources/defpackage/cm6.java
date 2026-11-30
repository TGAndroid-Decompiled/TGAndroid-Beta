package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cm6 implements b86 {
    public final lm6 a;

    public cm6(lm6 lm6Var) {
        this.a = lm6Var;
    }

    @Override
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.a.i0(tL_chatInviteExported);
    }

    @Override
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        lm6 lm6Var = this.a;
        ArrayList arrayList = lm6Var.j0;
        if (tLObject instanceof TLRPC.TL_messages_exportedChatInvite) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject).invite;
            lm6Var.e0(tL_chatInviteExported2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((TLRPC.TL_chatInviteExported) arrayList.get(i)).link.equals(tL_chatInviteExported.link)) {
                    if (tL_chatInviteExported2.revoked) {
                        dm6 k0 = lm6Var.k0();
                        arrayList.remove(i);
                        lm6Var.k0.add(0, tL_chatInviteExported2);
                        lm6Var.m0(k0);
                        return;
                    }
                    arrayList.set(i, tL_chatInviteExported2);
                    lm6Var.n0(true);
                    return;
                }
            }
        }
    }

    @Override
    public final void c(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_chatInviteExported) {
            hl.e3(new f66(this, tLObject, (byte) 28), 200L);
        }
    }
}
