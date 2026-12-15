package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gbb extends xf2 {
    public final boolean[] d1;
    public final pbb e1;
    public final ibb f1;

    public gbb(ibb ibbVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, pbb pbbVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = ibbVar;
        this.d1 = zArr;
        this.e1 = pbbVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            pbb pbbVar = this.e1;
            if (m41.a(pbbVar)) {
                m41.C(this.f1.a.first_name, pbbVar).j();
            }
        }
    }
}
