package defpackage;

import org.telegram.ui.ProfileActivity;
public final class g79 extends ws8 {
    public final ProfileActivity a;

    public g79(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final void F() {
        this.a.i0.getImageReceiver().u0(true, true);
    }

    @Override
    public final defpackage.dt8 M(defpackage.qh7 r11, org.telegram.tgnet.TLRPC.FileLocation r12, int r13, boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g79.M(qh7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):dt8");
    }

    @Override
    public final void g(String str, String str2, boolean z) {
        this.a.u0.p(str, str2, z);
    }
}
