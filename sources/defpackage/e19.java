package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class e19 extends zha {
    public final PremiumPreviewFragment e;

    public e19(PremiumPreviewFragment premiumPreviewFragment, d19 d19Var) {
        super(d19Var);
        this.e = premiumPreviewFragment;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.y0 = null;
    }
}
