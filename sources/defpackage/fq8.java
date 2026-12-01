package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class fq8 extends y5a {
    public final PremiumPreviewFragment e;

    public fq8(PremiumPreviewFragment premiumPreviewFragment, eq8 eq8Var) {
        super(eq8Var);
        this.e = premiumPreviewFragment;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.v0 = null;
    }
}
