package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class pt8 extends c9a {
    public final PremiumPreviewFragment e;

    public pt8(PremiumPreviewFragment premiumPreviewFragment, ot8 ot8Var) {
        super(ot8Var);
        this.e = premiumPreviewFragment;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.v0 = null;
    }
}
