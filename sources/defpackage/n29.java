package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class n29 extends gja {
    public final PremiumPreviewFragment e;

    public n29(PremiumPreviewFragment premiumPreviewFragment, m29 m29Var) {
        super(m29Var);
        this.e = premiumPreviewFragment;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.y0 = null;
    }
}
