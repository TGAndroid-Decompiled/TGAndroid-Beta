package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kh2 implements mf2 {
    public final TLObject a;
    public final long b;
    public final boolean c;
    public final ai2 d;

    public kh2(ai2 ai2Var, TLObject tLObject, long j, boolean z) {
        this.d = ai2Var;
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
        ai2 ai2Var = this.d;
        th2 th2Var = ai2Var.m1;
        if (th2Var != null) {
            long j = this.b;
            if (i == 1) {
                th2Var.b(j);
            } else {
                th2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            ai2Var.removeSelfFromStack();
        }
    }
}
