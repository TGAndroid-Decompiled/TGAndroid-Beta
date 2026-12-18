package defpackage;

import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class g79 implements View.OnClickListener {
    public final byte a;
    public final s79 b;

    public g79(s79 s79Var, byte b) {
        this.a = b;
        this.b = s79Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        s79 s79Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = s79Var.f;
                profileActivity.getMessagesController().H3(profileActivity, profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.h1)), null, profileActivity.getClassGuid(), null, false, false);
                return;
            default:
                ProfileActivity profileActivity2 = s79Var.f;
                profileActivity2.V4 = !profileActivity2.V4;
                if (!profileActivity2.U4) {
                    profileActivity2.U4 = true;
                }
                profileActivity2.B3();
                view.requestLayout();
                profileActivity2.d.g(profileActivity2.S3);
                int i = profileActivity2.M6;
                if (i >= 0) {
                    profileActivity2.c.g1(i, profileActivity2.N6 - profileActivity2.a.getPaddingTop());
                    return;
                }
                return;
        }
    }
}
