package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class lu8 extends eaa {
    public final PremiumPreviewFragment e;

    public lu8(PremiumPreviewFragment premiumPreviewFragment, ku8 ku8Var) {
        super(ku8Var);
        this.e = premiumPreviewFragment;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.v0 = null;
    }
}
