package defpackage;

import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class qt8 implements View.OnClickListener {
    public final byte a;
    public final cu8 b;

    public qt8(cu8 cu8Var, byte b) {
        this.a = b;
        this.b = cu8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        cu8 cu8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = cu8Var.e;
                profileActivity.getMessagesController().G3(profileActivity, profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)), null, profileActivity.getClassGuid(), null, false, false);
                return;
            default:
                ProfileActivity profileActivity2 = cu8Var.e;
                profileActivity2.S4 = !profileActivity2.S4;
                if (!profileActivity2.R4) {
                    profileActivity2.R4 = true;
                }
                profileActivity2.i3();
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
