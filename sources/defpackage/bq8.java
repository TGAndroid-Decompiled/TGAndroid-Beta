package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class bq8 extends u5a {
    public final PremiumPreviewFragment e;

    public bq8(PremiumPreviewFragment premiumPreviewFragment, aq8 aq8Var) {
        super(aq8Var);
        this.e = premiumPreviewFragment;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.v0 = null;
    }
}
