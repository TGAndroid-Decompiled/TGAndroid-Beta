package defpackage;

import org.telegram.ui.PrivacySettingsActivity;
public final class vs8 implements Runnable {
    public final byte a;
    public final PrivacySettingsActivity b;

    public vs8(PrivacySettingsActivity privacySettingsActivity, byte b) {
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
                a31 a31Var = new a31(privacySettingsActivity.getParentActivity(), null);
                a31Var.h(2131624009, new String[0]);
                a31Var.b.setText(of6.M0(2131742355, null));
                t31.g(privacySettingsActivity, a31Var, 1500).j();
                try {
                    privacySettingsActivity.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                privacySettingsActivity.E0();
                return;
        }
    }
}
