package defpackage;

import org.telegram.ui.PrivacySettingsActivity;
public final class t39 implements Runnable {
    public final byte a;
    public final PrivacySettingsActivity b;

    public t39(PrivacySettingsActivity privacySettingsActivity, byte b) {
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
                b51 b51Var = new b51(privacySettingsActivity.getParentActivity(), null);
                b51Var.h(2131624009, new String[0]);
                b51Var.b.setText(uo6.M0(2131742157, null));
                u51.g(privacySettingsActivity, b51Var, 1500).j();
                try {
                    privacySettingsActivity.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                privacySettingsActivity.M0();
                return;
        }
    }
}
