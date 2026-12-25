package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class r19 extends oia {
    public final PremiumPreviewFragment e;

    public r19(PremiumPreviewFragment premiumPreviewFragment, q19 q19Var) {
        super(q19Var);
        this.e = premiumPreviewFragment;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.y0 = null;
    }
}
