package defpackage;

import org.telegram.ui.PrivacyControlActivity;
public final class sp8 implements fe {
    public final byte a;
    public final PrivacyControlActivity b;

    public sp8(PrivacyControlActivity privacyControlActivity, byte b) {
        this.a = b;
        this.b = privacyControlActivity;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        PrivacyControlActivity privacyControlActivity = this.b;
        switch (b) {
            case 0:
                privacyControlActivity.J0();
                return;
            case 1:
                privacyControlActivity.finishFragment();
                return;
            default:
                privacyControlActivity.finishFragment();
                return;
        }
    }
}
