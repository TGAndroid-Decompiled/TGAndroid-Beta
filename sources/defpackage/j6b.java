package defpackage;

import org.telegram.tgnet.TLRPC;
public final class j6b extends te2 {
    public final boolean[] d1;
    public final s6b e1;
    public final l6b f1;

    public j6b(l6b l6bVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, s6b s6bVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = l6bVar;
        this.d1 = zArr;
        this.e1 = s6bVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            s6b s6bVar = this.e1;
            if (p31.a(s6bVar)) {
                p31.C(this.f1.a.first_name, s6bVar).j();
            }
        }
    }
}
