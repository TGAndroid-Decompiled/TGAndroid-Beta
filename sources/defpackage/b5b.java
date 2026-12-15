package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class b5b implements Runnable {
    public final byte a;
    public final e5b b;

    public b5b(e5b e5bVar, byte b) {
        this.a = b;
        this.b = e5bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e5b e5bVar = this.b;
        switch (b) {
            case 0:
                e5bVar.invalidate();
                bm.f3(new b5b(e5bVar, (byte) 1));
                return;
            default:
                d5b d5bVar = e5bVar.e;
                if (d5bVar != null) {
                    e5bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((wx8) d5bVar).b;
                    RectF rectF = ProfileActivity.s7;
                    profileActivity.r.setTranslationX(profileActivity.q2(profileActivity.U6, profileActivity.W6));
                    profileActivity.r.setTranslationY(profileActivity.r2(profileActivity.X6));
                    return;
                }
                return;
        }
    }
}
