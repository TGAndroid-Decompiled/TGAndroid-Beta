package defpackage;

import org.telegram.ui.PrivacySettingsActivity;
public final class t49 implements Runnable {
    public final byte a;
    public final PrivacySettingsActivity b;

    public t49(PrivacySettingsActivity privacySettingsActivity, byte b) {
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
                d51 d51Var = new d51(privacySettingsActivity.getParentActivity(), null);
                d51Var.h(2131624009, new String[0]);
                d51Var.b.setText(xo6.M0(2131742154, null));
                w51.g(privacySettingsActivity, d51Var, 1500).j();
                try {
                    privacySettingsActivity.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                privacySettingsActivity.M0();
                return;
        }
    }
}
