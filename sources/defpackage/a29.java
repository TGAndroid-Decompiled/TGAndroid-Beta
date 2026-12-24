package defpackage;

import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class a29 implements View.OnClickListener {
    public final byte a;
    public final n29 b;

    public a29(n29 n29Var, byte b) {
        this.a = b;
        this.b = n29Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        n29 n29Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = n29Var.e;
                profileActivity.getMessagesController().J3(profileActivity, profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.e1)), null, profileActivity.getClassGuid(), null, false, false);
                return;
            default:
                ProfileActivity profileActivity2 = n29Var.e;
                profileActivity2.S4 = !profileActivity2.S4;
                if (!profileActivity2.R4) {
                    profileActivity2.R4 = true;
                }
                profileActivity2.w3();
                view.requestLayout();
                profileActivity2.d.g(profileActivity2.P3);
                int i = profileActivity2.x6;
                if (i >= 0) {
                    profileActivity2.c.g1(i, profileActivity2.y6 - profileActivity2.a.getPaddingTop());
                    return;
                }
                return;
        }
    }
}
