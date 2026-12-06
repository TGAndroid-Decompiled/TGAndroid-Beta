package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class ks8 extends h8a {
    public final PremiumPreviewFragment e;

    public ks8(PremiumPreviewFragment premiumPreviewFragment, js8 js8Var) {
        super(js8Var);
        this.e = premiumPreviewFragment;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.v0 = null;
    }
}
