package defpackage;

import org.telegram.ui.PrivacySettingsActivity;
public final class bq8 implements Runnable {
    public final byte a;
    public final PrivacySettingsActivity b;

    public bq8(PrivacySettingsActivity privacySettingsActivity, byte b) {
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
                c31 c31Var = new c31(privacySettingsActivity.getParentActivity(), null);
                c31Var.h(2131624009, new String[0]);
                c31Var.b.setText(nd6.M0(2131742410, null));
                v31.g(privacySettingsActivity, c31Var, 1500).j();
                try {
                    privacySettingsActivity.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                privacySettingsActivity.E0();
                return;
        }
    }
}
