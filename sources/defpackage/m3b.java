package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class m3b implements Runnable {
    public final byte a;
    public final p3b b;

    public m3b(p3b p3bVar, byte b) {
        this.a = b;
        this.b = p3bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p3b p3bVar = this.b;
        switch (b) {
            case 0:
                p3bVar.invalidate();
                am.f3(new m3b(p3bVar, (byte) 1));
                return;
            default:
                o3b o3bVar = p3bVar.e;
                if (o3bVar != null) {
                    p3bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((tw8) o3bVar).b;
                    RectF rectF = ProfileActivity.s7;
                    profileActivity.r.setTranslationX(profileActivity.q2(profileActivity.U6, profileActivity.W6));
                    profileActivity.r.setTranslationY(profileActivity.r2(profileActivity.X6));
                    return;
                }
                return;
        }
    }
}
