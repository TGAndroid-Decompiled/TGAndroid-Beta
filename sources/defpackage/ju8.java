package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class ju8 extends caa {
    public final PremiumPreviewFragment e;

    public ju8(PremiumPreviewFragment premiumPreviewFragment, iu8 iu8Var) {
        super(iu8Var);
        this.e = premiumPreviewFragment;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.v0 = null;
    }
}
