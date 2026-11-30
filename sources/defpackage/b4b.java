package defpackage;

import org.telegram.tgnet.TLRPC;
public final class b4b extends yd2 {
    public final boolean[] d1;
    public final k4b e1;
    public final d4b f1;

    public b4b(d4b d4bVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, k4b k4bVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = d4bVar;
        this.d1 = zArr;
        this.e1 = k4bVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            k4b k4bVar = this.e1;
            if (e31.a(k4bVar)) {
                e31.C(this.f1.a.first_name, k4bVar).j();
            }
        }
    }
}
