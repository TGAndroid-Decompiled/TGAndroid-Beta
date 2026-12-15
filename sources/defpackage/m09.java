package defpackage;

import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class m09 implements View.OnClickListener {
    public final byte a;
    public final y09 b;

    public m09(y09 y09Var, byte b) {
        this.a = b;
        this.b = y09Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        y09 y09Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = y09Var.f;
                profileActivity.getMessagesController().H3(profileActivity, profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)), null, profileActivity.getClassGuid(), null, false, false);
                return;
            default:
                ProfileActivity profileActivity2 = y09Var.f;
                profileActivity2.S4 = !profileActivity2.S4;
                if (!profileActivity2.R4) {
                    profileActivity2.R4 = true;
                }
                profileActivity2.u3();
                view.requestLayout();
                profileActivity2.d.g(profileActivity2.P3);
                int i = profileActivity2.J6;
                if (i >= 0) {
                    profileActivity2.c.g1(i, profileActivity2.K6 - profileActivity2.a.getPaddingTop());
                    return;
                }
                return;
        }
    }
}
