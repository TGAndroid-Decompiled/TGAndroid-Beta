package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class q3b implements Runnable {
    public final byte a;
    public final t3b b;

    public q3b(t3b t3bVar, byte b) {
        this.a = b;
        this.b = t3bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t3b t3bVar = this.b;
        switch (b) {
            case 0:
                t3bVar.invalidate();
                bm.f3(new q3b(t3bVar, (byte) 1));
                return;
            default:
                s3b s3bVar = t3bVar.e;
                if (s3bVar != null) {
                    t3bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((cx8) s3bVar).b;
                    RectF rectF = ProfileActivity.s7;
                    profileActivity.r.setTranslationX(profileActivity.p2(profileActivity.U6, profileActivity.W6));
                    profileActivity.r.setTranslationY(profileActivity.q2(profileActivity.X6));
                    return;
                }
                return;
        }
    }
}
