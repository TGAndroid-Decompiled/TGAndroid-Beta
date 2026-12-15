package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kq6 implements jc6 {
    public final tq6 a;

    public kq6(tq6 tq6Var) {
        this.a = tq6Var;
    }

    @Override
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.a.k0(tL_chatInviteExported);
    }

    @Override
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        tq6 tq6Var = this.a;
        ArrayList arrayList = tq6Var.j0;
        if (tLObject instanceof TLRPC.TL_messages_exportedChatInvite) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject).invite;
            tq6Var.g0(tL_chatInviteExported2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((TLRPC.TL_chatInviteExported) arrayList.get(i)).link.equals(tL_chatInviteExported.link)) {
                    if (tL_chatInviteExported2.revoked) {
                        lq6 m0 = tq6Var.m0();
                        arrayList.remove(i);
                        tq6Var.k0.add(0, tL_chatInviteExported2);
                        tq6Var.o0(m0);
                        return;
                    }
                    arrayList.set(i, tL_chatInviteExported2);
                    tq6Var.p0(true);
                    return;
                }
            }
        }
    }

    @Override
    public final void c(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_chatInviteExported) {
            bm.g3(new lo6(this, tLObject, (byte) 2), 200L);
        }
    }
}
