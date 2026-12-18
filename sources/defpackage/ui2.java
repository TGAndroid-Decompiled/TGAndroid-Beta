package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ui2 extends ah2 {
    public final boolean[] g1;
    public final long h1;
    public final mj2 i1;

    public ui2(mj2 mj2Var, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, TLRPC.TL_chatBannedRights tL_chatBannedRights2, String str, int i, boolean[] zArr, long j3) {
        super(j, j2, tL_chatAdminRights, tL_chatBannedRights, tL_chatBannedRights2, str, i, true, false, null);
        this.i1 = mj2Var;
        this.g1 = zArr;
        this.h1 = j3;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            mj2 mj2Var = this.i1;
            if (d51.a(mj2Var)) {
                long j = this.h1;
                if (j > 0) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        d51.C(X1.first_name, mj2Var).j();
                        return;
                    }
                    return;
                }
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
                if (M0 != null) {
                    d51.C(M0.title, mj2Var).j();
                }
            }
        }
    }
}
