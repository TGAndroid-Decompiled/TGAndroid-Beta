package defpackage;

import org.telegram.ui.PrivacySettingsActivity;
public final class o49 implements Runnable {
    public final byte a;
    public final PrivacySettingsActivity b;

    public o49(PrivacySettingsActivity privacySettingsActivity, byte b) {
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
                x41 x41Var = new x41(privacySettingsActivity.getParentActivity(), null);
                x41Var.h(2131624009, new String[0]);
                x41Var.b.setText(qo6.M0(2131742157, null));
                q51.g(privacySettingsActivity, x41Var, 1500).j();
                try {
                    privacySettingsActivity.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                privacySettingsActivity.M0();
                return;
        }
    }
}
