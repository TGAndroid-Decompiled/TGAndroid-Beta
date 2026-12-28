package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class f2f extends q2f {
    public final TwoStepVerificationActivity k0;

    public f2f(TwoStepVerificationActivity twoStepVerificationActivity, int i, p3d p3dVar) {
        super(i, 4, p3dVar);
        this.k0 = twoStepVerificationActivity;
    }

    @Override
    public final void J0() {
        this.k0.M = true;
    }
}
