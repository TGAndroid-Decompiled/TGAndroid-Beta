package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vf2 implements wd2 {
    public final TLObject a;
    public final long b;
    public final boolean c;
    public final lg2 d;

    public vf2(lg2 lg2Var, TLObject tLObject, long j, boolean z) {
        this.d = lg2Var;
        this.a = tLObject;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void a(TLRPC.User user) {
        this.d.v0(user);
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
        lg2 lg2Var = this.d;
        eg2 eg2Var = lg2Var.m1;
        if (eg2Var != null) {
            long j = this.b;
            if (i == 1) {
                eg2Var.b(j);
            } else {
                eg2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            lg2Var.removeSelfFromStack();
        }
    }
}
