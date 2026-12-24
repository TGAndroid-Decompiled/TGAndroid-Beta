package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class r29 extends oja {
    public final PremiumPreviewFragment e;

    public r29(PremiumPreviewFragment premiumPreviewFragment, q29 q29Var) {
        super(q29Var);
        this.e = premiumPreviewFragment;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.y0 = null;
    }
}
