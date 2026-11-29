package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tl6 implements s76 {
    public final cm6 a;

    public tl6(cm6 cm6Var) {
        this.a = cm6Var;
    }

    @Override
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.a.j0(tL_chatInviteExported);
    }

    @Override
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        cm6 cm6Var = this.a;
        ArrayList arrayList = cm6Var.j0;
        if (tLObject instanceof TLRPC.TL_messages_exportedChatInvite) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject).invite;
            cm6Var.f0(tL_chatInviteExported2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((TLRPC.TL_chatInviteExported) arrayList.get(i)).link.equals(tL_chatInviteExported.link)) {
                    if (tL_chatInviteExported2.revoked) {
                        ul6 l0 = cm6Var.l0();
                        arrayList.remove(i);
                        cm6Var.k0.add(0, tL_chatInviteExported2);
                        cm6Var.n0(l0);
                        return;
                    }
                    arrayList.set(i, tL_chatInviteExported2);
                    cm6Var.o0(true);
                    return;
                }
            }
        }
    }

    @Override
    public final void c(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_chatInviteExported) {
            hm.d3(new x56(this, tLObject, (byte) 28), 200L);
        }
    }
}
