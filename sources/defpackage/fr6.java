package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fr6 implements ad6 {
    public final or6 a;

    public fr6(or6 or6Var) {
        this.a = or6Var;
    }

    @Override
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.a.j0(tL_chatInviteExported);
    }

    @Override
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        or6 or6Var = this.a;
        ArrayList arrayList = or6Var.j0;
        if (tLObject instanceof TLRPC.TL_messages_exportedChatInvite) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject).invite;
            or6Var.f0(tL_chatInviteExported2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((TLRPC.TL_chatInviteExported) arrayList.get(i)).link.equals(tL_chatInviteExported.link)) {
                    if (tL_chatInviteExported2.revoked) {
                        gr6 l0 = or6Var.l0();
                        arrayList.remove(i);
                        or6Var.k0.add(0, tL_chatInviteExported2);
                        or6Var.n0(l0);
                        return;
                    }
                    arrayList.set(i, tL_chatInviteExported2);
                    or6Var.p0(true);
                    return;
                }
            }
        }
    }

    @Override
    public final void c(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_chatInviteExported) {
            bm.h3(new xo6(this, tLObject, (byte) 3), 200L);
        }
    }
}
