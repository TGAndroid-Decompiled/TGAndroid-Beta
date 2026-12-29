package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kbb extends mf2 {
    public final boolean[] g1;
    public final sbb h1;
    public final mbb i1;

    public kbb(mbb mbbVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, sbb sbbVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.i1 = mbbVar;
        this.g1 = zArr;
        this.h1 = sbbVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            sbb sbbVar = this.h1;
            if (v41.a(sbbVar)) {
                v41.C(this.i1.a.first_name, sbbVar).j();
            }
        }
    }
}
