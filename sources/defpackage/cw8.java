package defpackage;

import org.telegram.ui.PrivacySettingsActivity;
public final class cw8 implements Runnable {
    public final byte a;
    public final PrivacySettingsActivity b;

    public cw8(PrivacySettingsActivity privacySettingsActivity, byte b) {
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
                u31 u31Var = new u31(privacySettingsActivity.getParentActivity(), null);
                u31Var.h(2131624009, new String[0]);
                u31Var.b.setText(ki6.M0(2131742157, null));
                n41.g(privacySettingsActivity, u31Var, 1500).j();
                try {
                    privacySettingsActivity.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                privacySettingsActivity.M0();
                return;
        }
    }
}
