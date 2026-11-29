package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class bya implements Runnable {
    public final byte a;
    public final eya b;

    public bya(eya eyaVar, byte b) {
        this.a = b;
        this.b = eyaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eya eyaVar = this.b;
        switch (b) {
            case 0:
                eyaVar.invalidate();
                hm.c3(new bya(eyaVar, (byte) 1));
                return;
            default:
                dya dyaVar = eyaVar.e;
                if (dyaVar != null) {
                    eyaVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((qr8) dyaVar).b;
                    RectF rectF = ProfileActivity.e7;
                    profileActivity.r.setTranslationX(profileActivity.h2(profileActivity.G6, profileActivity.I6));
                    profileActivity.r.setTranslationY(profileActivity.i2(profileActivity.J6));
                    return;
                }
                return;
        }
    }
}
