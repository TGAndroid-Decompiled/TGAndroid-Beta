package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mbb extends xf2 {
    public final boolean[] d1;
    public final vbb e1;
    public final obb f1;

    public mbb(obb obbVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, vbb vbbVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = obbVar;
        this.d1 = zArr;
        this.e1 = vbbVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            vbb vbbVar = this.e1;
            if (m41.a(vbbVar)) {
                m41.C(this.f1.a.first_name, vbbVar).j();
            }
        }
    }
}
