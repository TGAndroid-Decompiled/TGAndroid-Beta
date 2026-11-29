package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rg2 implements te2 {
    public final TLObject a;
    public final long b;
    public final boolean c;
    public final hh2 d;

    public rg2(hh2 hh2Var, TLObject tLObject, long j, boolean z) {
        this.d = hh2Var;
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
        hh2 hh2Var = this.d;
        ah2 ah2Var = hh2Var.m1;
        if (ah2Var != null) {
            long j = this.b;
            if (i == 1) {
                ah2Var.b(j);
            } else {
                ah2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            hh2Var.removeSelfFromStack();
        }
    }
}
