package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class ft8 extends u8a {
    public final PremiumPreviewFragment e;

    public ft8(PremiumPreviewFragment premiumPreviewFragment, et8 et8Var) {
        super(et8Var);
        this.e = premiumPreviewFragment;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.v0 = null;
    }
}
