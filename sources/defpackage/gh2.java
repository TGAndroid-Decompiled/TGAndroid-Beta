package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gh2 implements if2 {
    public final TLObject a;
    public final long b;
    public final boolean c;
    public final wh2 d;

    public gh2(wh2 wh2Var, TLObject tLObject, long j, boolean z) {
        this.d = wh2Var;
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
        wh2 wh2Var = this.d;
        ph2 ph2Var = wh2Var.m1;
        if (ph2Var != null) {
            long j = this.b;
            if (i == 1) {
                ph2Var.b(j);
            } else {
                ph2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            wh2Var.removeSelfFromStack();
        }
    }
}
