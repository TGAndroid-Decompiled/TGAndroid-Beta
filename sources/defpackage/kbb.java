package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kbb extends xf2 {
    public final boolean[] d1;
    public final tbb e1;
    public final mbb f1;

    public kbb(mbb mbbVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, tbb tbbVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = mbbVar;
        this.d1 = zArr;
        this.e1 = tbbVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            tbb tbbVar = this.e1;
            if (m41.a(tbbVar)) {
                m41.C(this.f1.a.first_name, tbbVar).j();
            }
        }
    }
}
