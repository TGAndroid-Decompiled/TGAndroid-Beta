package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fh2 implements if2 {
    public final TLObject a;
    public final long b;
    public final boolean c;
    public final uh2 d;

    public fh2(uh2 uh2Var, TLObject tLObject, long j, boolean z) {
        this.d = uh2Var;
        this.a = tLObject;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void a(qzc qzcVar) {
        this.d.E0(qzcVar);
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            channelParticipant.admin_rights = tL_chatAdminRights;
            channelParticipant.banned_rights = tL_chatBannedRights;
            channelParticipant.rank = str;
        }
        uh2 uh2Var = this.d;
        nh2 nh2Var = uh2Var.p1;
        if (nh2Var != null) {
            long j = this.b;
            if (i == 1) {
                nh2Var.b(j);
            } else {
                nh2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            uh2Var.removeSelfFromStack();
        }
    }
}
