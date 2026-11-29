package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class ao8 extends w3a {
    public final PremiumPreviewFragment e;

    public ao8(PremiumPreviewFragment premiumPreviewFragment, zn8 zn8Var) {
        super(zn8Var);
        this.e = premiumPreviewFragment;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.v0 = null;
    }
}
