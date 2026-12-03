package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class tq8 extends n6a {
    public final PremiumPreviewFragment e;

    public tq8(PremiumPreviewFragment premiumPreviewFragment, sq8 sq8Var) {
        super(sq8Var);
        this.e = premiumPreviewFragment;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.v0 = null;
    }
}
