package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bh2 implements df2 {
    public final TLObject a;
    public final long b;
    public final boolean c;
    public final rh2 d;

    public bh2(rh2 rh2Var, TLObject tLObject, long j, boolean z) {
        this.d = rh2Var;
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
        rh2 rh2Var = this.d;
        kh2 kh2Var = rh2Var.m1;
        if (kh2Var != null) {
            long j = this.b;
            if (i == 1) {
                kh2Var.b(j);
            } else {
                kh2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            rh2Var.removeSelfFromStack();
        }
    }
}
