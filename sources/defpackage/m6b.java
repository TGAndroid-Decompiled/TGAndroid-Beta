package defpackage;

import org.telegram.tgnet.TLRPC;
public final class m6b extends te2 {
    public final boolean[] d1;
    public final v6b e1;
    public final o6b f1;

    public m6b(o6b o6bVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, v6b v6bVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = o6bVar;
        this.d1 = zArr;
        this.e1 = v6bVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            v6b v6bVar = this.e1;
            if (p31.a(v6bVar)) {
                p31.C(this.f1.a.first_name, v6bVar).j();
            }
        }
    }
}
