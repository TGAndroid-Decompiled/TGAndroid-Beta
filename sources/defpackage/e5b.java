package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class e5b implements Runnable {
    public final byte a;
    public final h5b b;

    public e5b(h5b h5bVar, byte b) {
        this.a = b;
        this.b = h5bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h5b h5bVar = this.b;
        switch (b) {
            case 0:
                h5bVar.invalidate();
                nm.h3(new e5b(h5bVar, (byte) 1));
                return;
            default:
                g5b g5bVar = h5bVar.e;
                if (g5bVar != null) {
                    h5bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((ez8) g5bVar).b;
                    RectF rectF = ProfileActivity.o7;
                    profileActivity.r.setTranslationX(profileActivity.u2(profileActivity.Q6, profileActivity.S6));
                    profileActivity.r.setTranslationY(profileActivity.v2(profileActivity.T6));
                    return;
                }
                return;
        }
    }
}
