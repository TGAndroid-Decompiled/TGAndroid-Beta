package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class iya implements Runnable {
    public final byte a;
    public final lya b;

    public iya(lya lyaVar, byte b) {
        this.a = b;
        this.b = lyaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lya lyaVar = this.b;
        switch (b) {
            case 0:
                lyaVar.invalidate();
                pm.h3(new iya(lyaVar, (byte) 1));
                return;
            default:
                kya kyaVar = lyaVar.e;
                if (kyaVar != null) {
                    lyaVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((eu8) kyaVar).b;
                    RectF rectF = ProfileActivity.o7;
                    profileActivity.r.setTranslationX(profileActivity.u2(profileActivity.Q6, profileActivity.S6));
                    profileActivity.r.setTranslationY(profileActivity.v2(profileActivity.T6));
                    return;
                }
                return;
        }
    }
}
