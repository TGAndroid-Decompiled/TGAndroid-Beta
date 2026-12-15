package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class c5b implements Runnable {
    public final byte a;
    public final f5b b;

    public c5b(f5b f5bVar, byte b) {
        this.a = b;
        this.b = f5bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f5b f5bVar = this.b;
        switch (b) {
            case 0:
                f5bVar.invalidate();
                bm.f3(new c5b(f5bVar, (byte) 1));
                return;
            default:
                e5b e5bVar = f5bVar.e;
                if (e5bVar != null) {
                    f5bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((xx8) e5bVar).b;
                    RectF rectF = ProfileActivity.s7;
                    profileActivity.r.setTranslationX(profileActivity.q2(profileActivity.U6, profileActivity.W6));
                    profileActivity.r.setTranslationY(profileActivity.r2(profileActivity.X6));
                    return;
                }
                return;
        }
    }
}
