package defpackage;

import org.telegram.tgnet.TLRPC;
public final class t9b extends of2 {
    public final boolean[] d1;
    public final cab e1;
    public final v9b f1;

    public t9b(v9b v9bVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, cab cabVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = v9bVar;
        this.d1 = zArr;
        this.e1 = cabVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            cab cabVar = this.e1;
            if (m41.a(cabVar)) {
                m41.C(this.f1.a.first_name, cabVar).j();
            }
        }
    }
}
