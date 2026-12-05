package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class m2b implements Runnable {
    public final byte a;
    public final p2b b;

    public m2b(p2b p2bVar, byte b) {
        this.a = b;
        this.b = p2bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p2b p2bVar = this.b;
        switch (b) {
            case 0:
                p2bVar.invalidate();
                pl.e3(new m2b(p2bVar, (byte) 1));
                return;
            default:
                o2b o2bVar = p2bVar.e;
                if (o2bVar != null) {
                    p2bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((sv8) o2bVar).b;
                    RectF rectF = ProfileActivity.a7;
                    profileActivity.r.setTranslationX(profileActivity.g2(profileActivity.C6, profileActivity.E6));
                    profileActivity.r.setTranslationY(profileActivity.h2(profileActivity.F6));
                    return;
                }
                return;
        }
    }
}
