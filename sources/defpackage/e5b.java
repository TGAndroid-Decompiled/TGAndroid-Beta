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
                bm.f3(new e5b(h5bVar, (byte) 1));
                return;
            default:
                g5b g5bVar = h5bVar.e;
                if (g5bVar != null) {
                    h5bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((zx8) g5bVar).b;
                    RectF rectF = ProfileActivity.s7;
                    profileActivity.r.setTranslationX(profileActivity.q2(profileActivity.U6, profileActivity.W6));
                    profileActivity.r.setTranslationY(profileActivity.r2(profileActivity.X6));
                    return;
                }
                return;
        }
    }
}
