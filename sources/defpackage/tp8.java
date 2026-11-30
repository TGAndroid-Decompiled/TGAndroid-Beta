package defpackage;

import org.telegram.ui.PrivacySettingsActivity;
public final class tp8 implements Runnable {
    public final byte a;
    public final PrivacySettingsActivity b;

    public tp8(PrivacySettingsActivity privacySettingsActivity, byte b) {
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
                d21 d21Var = new d21(privacySettingsActivity.getParentActivity(), null);
                d21Var.h(2131624009, new String[0]);
                d21Var.b.setText(sc6.M0(2131742434, null));
                w21.g(privacySettingsActivity, d21Var, 1500).j();
                try {
                    privacySettingsActivity.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                privacySettingsActivity.D0();
                return;
        }
    }
}
