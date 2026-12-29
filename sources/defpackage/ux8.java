package defpackage;

import org.telegram.ui.PrivacySettingsActivity;
public final class ux8 implements Runnable {
    public final byte a;
    public final PrivacySettingsActivity b;

    public ux8(PrivacySettingsActivity privacySettingsActivity, byte b) {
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
                privacySettingsActivity.V = true;
                return;
            case 1:
                privacySettingsActivity.c.dismiss();
                return;
            default:
                privacySettingsActivity.getClass();
                v31 v31Var = new v31(privacySettingsActivity.getParentActivity(), null);
                v31Var.h(2131624009, new String[0]);
                v31Var.b.setText(fj6.M0(2131742122, null));
                o41.g(privacySettingsActivity, v31Var, 1500).j();
                try {
                    privacySettingsActivity.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                privacySettingsActivity.M0();
                return;
        }
    }
}
