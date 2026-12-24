package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gx6 implements bj6 {
    public final qx6 a;

    public gx6(qx6 qx6Var) {
        this.a = qx6Var;
    }

    @Override
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.a.q0(tL_chatInviteExported);
    }

    @Override
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        qx6 qx6Var = this.a;
        ArrayList arrayList = qx6Var.m0;
        if (tLObject instanceof TLRPC.TL_messages_exportedChatInvite) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject).invite;
            qx6Var.m0(tL_chatInviteExported2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((TLRPC.TL_chatInviteExported) arrayList.get(i)).link.equals(tL_chatInviteExported.link)) {
                    if (tL_chatInviteExported2.revoked) {
                        hx6 s0 = qx6Var.s0();
                        arrayList.remove(i);
                        qx6Var.n0.add(0, tL_chatInviteExported2);
                        qx6Var.u0(s0);
                        return;
                    }
                    arrayList.set(i, tL_chatInviteExported2);
                    qx6Var.w0(true);
                    return;
                }
            }
        }
    }

    @Override
    public final void c(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_chatInviteExported) {
            cn.h3(new kt6(this, tLObject, (byte) 11), 200L);
        }
    }
}
