package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ex6 implements zi6 {
    public final nx6 a;

    public ex6(nx6 nx6Var) {
        this.a = nx6Var;
    }

    @Override
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.a.q0(tL_chatInviteExported);
    }

    @Override
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        nx6 nx6Var = this.a;
        ArrayList arrayList = nx6Var.m0;
        if (tLObject instanceof TLRPC.TL_messages_exportedChatInvite) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject).invite;
            nx6Var.m0(tL_chatInviteExported2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((TLRPC.TL_chatInviteExported) arrayList.get(i)).link.equals(tL_chatInviteExported.link)) {
                    if (tL_chatInviteExported2.revoked) {
                        fx6 s0 = nx6Var.s0();
                        arrayList.remove(i);
                        nx6Var.n0.add(0, tL_chatInviteExported2);
                        nx6Var.v0(s0);
                        return;
                    }
                    arrayList.set(i, tL_chatInviteExported2);
                    nx6Var.w0(true);
                    return;
                }
            }
        }
    }

    @Override
    public final void c(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_chatInviteExported) {
            cn.h3(new ht6(this, tLObject, (byte) 11), 200L);
        }
    }
}
