package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class iu8 extends baa {
    public final PremiumPreviewFragment e;

    public iu8(PremiumPreviewFragment premiumPreviewFragment, hu8 hu8Var) {
        super(hu8Var);
        this.e = premiumPreviewFragment;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.v0 = null;
    }
}
