package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class ds8 extends w7a {
    public final PremiumPreviewFragment e;

    public ds8(PremiumPreviewFragment premiumPreviewFragment, cs8 cs8Var) {
        super(cs8Var);
        this.e = premiumPreviewFragment;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.v0 = null;
    }
}
