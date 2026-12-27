package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rj2 implements rh2 {
    public final TLObject a;
    public final long b;
    public final boolean c;
    public final hk2 d;

    public rj2(hk2 hk2Var, TLObject tLObject, long j, boolean z) {
        this.d = hk2Var;
        this.a = tLObject;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void a(TLRPC.User user) {
        this.d.E0(user);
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
        hk2 hk2Var = this.d;
        ak2 ak2Var = hk2Var.p1;
        if (ak2Var != null) {
            long j = this.b;
            if (i == 1) {
                ak2Var.b(j);
            } else {
                ak2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            hk2Var.removeSelfFromStack();
        }
    }
}
