package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class og2 implements qe2 {
    public final TLObject a;
    public final long b;
    public final boolean c;
    public final eh2 d;

    public og2(eh2 eh2Var, TLObject tLObject, long j, boolean z) {
        this.d = eh2Var;
        this.a = tLObject;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void a(TLRPC.User user) {
        this.d.w0(user);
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
        eh2 eh2Var = this.d;
        xg2 xg2Var = eh2Var.m1;
        if (xg2Var != null) {
            long j = this.b;
            if (i == 1) {
                xg2Var.b(j);
            } else {
                xg2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            eh2Var.removeSelfFromStack();
        }
    }
}
