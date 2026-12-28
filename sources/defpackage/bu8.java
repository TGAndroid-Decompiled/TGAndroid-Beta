package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class bu8 extends m9a {
    public final PremiumPreviewFragment e;

    public bu8(PremiumPreviewFragment premiumPreviewFragment, au8 au8Var) {
        super(au8Var);
        this.e = premiumPreviewFragment;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.y0 = null;
    }
}
