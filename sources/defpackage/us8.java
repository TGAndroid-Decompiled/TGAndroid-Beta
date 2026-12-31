package defpackage;

import org.telegram.ui.PrivacySettingsActivity;
public final class us8 implements Runnable {
    public final byte a;
    public final PrivacySettingsActivity b;

    public us8(PrivacySettingsActivity privacySettingsActivity, byte b) {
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
                j31 j31Var = new j31(privacySettingsActivity.getParentActivity(), null);
                j31Var.h(2131624009, new String[0]);
                j31Var.b.setText(rf6.M0(2131742120, null));
                c41.g(privacySettingsActivity, j31Var, 1500).j();
                try {
                    privacySettingsActivity.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                privacySettingsActivity.M0();
                return;
        }
    }
}
