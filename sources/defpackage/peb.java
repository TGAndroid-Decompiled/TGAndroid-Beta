package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class peb implements Runnable {
    public final byte a;
    public final seb b;

    public peb(seb sebVar, byte b) {
        this.a = b;
        this.b = sebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                sebVar.invalidate();
                an.h3(new peb(sebVar, (byte) 1));
                return;
            default:
                reb rebVar = sebVar.e;
                if (rebVar != null) {
                    sebVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((b69) rebVar).b;
                    RectF rectF = ProfileActivity.o7;
                    profileActivity.r.setTranslationX(profileActivity.u2(profileActivity.Q6, profileActivity.S6));
                    profileActivity.r.setTranslationY(profileActivity.v2(profileActivity.T6));
                    return;
                }
                return;
        }
    }
}
