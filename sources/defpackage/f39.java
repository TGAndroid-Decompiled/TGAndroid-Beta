package defpackage;

import org.telegram.ui.PrivacySettingsActivity;
public final class f39 implements Runnable {
    public final byte a;
    public final PrivacySettingsActivity b;

    public f39(PrivacySettingsActivity privacySettingsActivity, byte b) {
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
                d41 d41Var = new d41(privacySettingsActivity.getParentActivity(), null);
                d41Var.h(2131624009, new String[0]);
                d41Var.b.setText(on6.M0(2131742230, null));
                w41.g(privacySettingsActivity, d41Var, 1500).j();
                try {
                    privacySettingsActivity.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                privacySettingsActivity.M0();
                return;
        }
    }
}
