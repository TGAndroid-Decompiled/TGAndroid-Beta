package defpackage;

import org.telegram.ui.PrivacySettingsActivity;
public final class hs8 implements Runnable {
    public final byte a;
    public final PrivacySettingsActivity b;

    public hs8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 0:
                privacySettingsActivity.a.f();
                privacySettingsActivity.S = true;
                return;
            case 1:
                privacySettingsActivity.c.dismiss();
                return;
            default:
                privacySettingsActivity.getClass();
                o21 o21Var = new o21(privacySettingsActivity.getParentActivity(), null);
                o21Var.h(2131624009, new String[0]);
                o21Var.b.setText(ue6.M0(2131742359, null));
                h31.g(privacySettingsActivity, o21Var, 1500).j();
                try {
                    privacySettingsActivity.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                privacySettingsActivity.E0();
                return;
        }
    }
}
