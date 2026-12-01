package defpackage;

import org.telegram.tgnet.TLRPC;
public final class n6b extends te2 {
    public final boolean[] d1;
    public final w6b e1;
    public final p6b f1;

    public n6b(p6b p6bVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, w6b w6bVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = p6bVar;
        this.d1 = zArr;
        this.e1 = w6bVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            w6b w6bVar = this.e1;
            if (p31.a(w6bVar)) {
                p31.C(this.f1.a.first_name, w6bVar).j();
            }
        }
    }
}
