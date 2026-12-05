package defpackage;

import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class ay8 implements View.OnClickListener {
    public final byte a;
    public final my8 b;

    public ay8(my8 my8Var, byte b) {
        this.a = b;
        this.b = my8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        my8 my8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = my8Var.e;
                profileActivity.getMessagesController().H3(profileActivity, profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)), null, profileActivity.getClassGuid(), null, false, false);
                return;
            default:
                ProfileActivity profileActivity2 = my8Var.e;
                profileActivity2.S4 = !profileActivity2.S4;
                if (!profileActivity2.R4) {
                    profileActivity2.R4 = true;
                }
                profileActivity2.j3();
                view.requestLayout();
                profileActivity2.d.g(profileActivity2.P3);
                int i = profileActivity2.r6;
                if (i >= 0) {
                    profileActivity2.c.g1(i, profileActivity2.s6 - profileActivity2.a.getPaddingTop());
                    return;
                }
                return;
        }
    }
}
