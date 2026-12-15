package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class fu8 extends y9a {
    public final PremiumPreviewFragment e;

    public fu8(PremiumPreviewFragment premiumPreviewFragment, eu8 eu8Var) {
        super(eu8Var);
        this.e = premiumPreviewFragment;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.v0 = null;
    }
}
