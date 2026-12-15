package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nq6 implements mc6 {
    public final wq6 a;

    public nq6(wq6 wq6Var) {
        this.a = wq6Var;
    }

    @Override
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.a.k0(tL_chatInviteExported);
    }

    @Override
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        wq6 wq6Var = this.a;
        ArrayList arrayList = wq6Var.j0;
        if (tLObject instanceof TLRPC.TL_messages_exportedChatInvite) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject).invite;
            wq6Var.g0(tL_chatInviteExported2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((TLRPC.TL_chatInviteExported) arrayList.get(i)).link.equals(tL_chatInviteExported.link)) {
                    if (tL_chatInviteExported2.revoked) {
                        oq6 m0 = wq6Var.m0();
                        arrayList.remove(i);
                        wq6Var.k0.add(0, tL_chatInviteExported2);
                        wq6Var.o0(m0);
                        return;
                    }
                    arrayList.set(i, tL_chatInviteExported2);
                    wq6Var.p0(true);
                    return;
                }
            }
        }
    }

    @Override
    public final void c(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_chatInviteExported) {
            bm.g3(new oo6(this, tLObject, (byte) 2), 200L);
        }
    }
}
