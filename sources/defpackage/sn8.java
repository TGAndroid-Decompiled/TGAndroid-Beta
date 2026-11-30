package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class sn8 extends o3a {
    public final PremiumPreviewFragment e;

    public sn8(PremiumPreviewFragment premiumPreviewFragment, rn8 rn8Var) {
        super(rn8Var);
        this.e = premiumPreviewFragment;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.v0 = null;
    }
}
