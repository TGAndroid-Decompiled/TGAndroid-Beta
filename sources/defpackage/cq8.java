package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class cq8 implements Runnable {
    public final byte a;
    public final PremiumPreviewFragment b;

    public cq8(PremiumPreviewFragment premiumPreviewFragment, byte b) {
        this.a = b;
        this.b = premiumPreviewFragment;
    }

    @Override
    public final void run() {
        byte b = this.a;
        PremiumPreviewFragment premiumPreviewFragment = this.b;
        switch (b) {
            case 0:
                premiumPreviewFragment.a.postOnAnimation(new cq8(premiumPreviewFragment, (byte) 2));
                return;
            case 1:
                premiumPreviewFragment.getMediaDataController().U0(false);
                return;
            default:
                premiumPreviewFragment.n0();
                return;
        }
    }
}
