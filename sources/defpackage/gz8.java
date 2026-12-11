package defpackage;

import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class gz8 implements View.OnClickListener {
    public final byte a;
    public final uz8 b;

    public gz8(uz8 uz8Var, byte b) {
        this.a = b;
        this.b = uz8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        uz8 uz8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = uz8Var.f;
                profileActivity.getMessagesController().H3(profileActivity, profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)), null, profileActivity.getClassGuid(), null, false, false);
                return;
            default:
                ProfileActivity profileActivity2 = uz8Var.f;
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
