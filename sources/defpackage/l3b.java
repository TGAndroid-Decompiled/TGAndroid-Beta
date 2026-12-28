package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class l3b implements Runnable {
    public final byte a;
    public final o3b b;

    public l3b(o3b o3bVar, byte b) {
        this.a = b;
        this.b = o3bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o3b o3bVar = this.b;
        switch (b) {
            case 0:
                o3bVar.invalidate();
                nm.h3(new l3b(o3bVar, (byte) 1));
                return;
            default:
                n3b n3bVar = o3bVar.e;
                if (n3bVar != null) {
                    o3bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((nx8) n3bVar).b;
                    RectF rectF = ProfileActivity.o7;
                    profileActivity.r.setTranslationX(profileActivity.u2(profileActivity.Q6, profileActivity.S6));
                    profileActivity.r.setTranslationY(profileActivity.v2(profileActivity.T6));
                    return;
                }
                return;
        }
    }
}
