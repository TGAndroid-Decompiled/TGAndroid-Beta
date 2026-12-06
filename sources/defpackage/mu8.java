package defpackage;

import org.telegram.ui.PrivacySettingsActivity;
public final class mu8 implements Runnable {
    public final byte a;
    public final PrivacySettingsActivity b;

    public mu8(PrivacySettingsActivity privacySettingsActivity, byte b) {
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
                g31 g31Var = new g31(privacySettingsActivity.getParentActivity(), null);
                g31Var.h(2131624009, new String[0]);
                g31Var.b.setText(fg6.M0(2131742311, null));
                z31.g(privacySettingsActivity, g31Var, 1500).j();
                try {
                    privacySettingsActivity.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                privacySettingsActivity.E0();
                return;
        }
    }
}
