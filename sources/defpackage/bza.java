package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class bza implements Runnable {
    public final byte a;
    public final eza b;

    public bza(eza ezaVar, byte b) {
        this.a = b;
        this.b = ezaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eza ezaVar = this.b;
        switch (b) {
            case 0:
                ezaVar.invalidate();
                hl.d3(new bza(ezaVar, (byte) 1));
                return;
            default:
                dza dzaVar = ezaVar.e;
                if (dzaVar != null) {
                    ezaVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((qs8) dzaVar).b;
                    RectF rectF = ProfileActivity.Z6;
                    profileActivity.r.setTranslationX(profileActivity.f2(profileActivity.B6, profileActivity.D6));
                    profileActivity.r.setTranslationY(profileActivity.g2(profileActivity.E6));
                    return;
                }
                return;
        }
    }
}
