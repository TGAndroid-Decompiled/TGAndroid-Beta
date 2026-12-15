package defpackage;

import org.telegram.tgnet.TLRPC;
public final class jbb extends xf2 {
    public final boolean[] d1;
    public final sbb e1;
    public final lbb f1;

    public jbb(lbb lbbVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, sbb sbbVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = lbbVar;
        this.d1 = zArr;
        this.e1 = sbbVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            sbb sbbVar = this.e1;
            if (m41.a(sbbVar)) {
                m41.C(this.f1.a.first_name, sbbVar).j();
            }
        }
    }
}
