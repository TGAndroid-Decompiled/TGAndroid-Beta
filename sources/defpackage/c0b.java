package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class c0b implements Runnable {
    public final byte a;
    public final f0b b;

    public c0b(f0b f0bVar, byte b) {
        this.a = b;
        this.b = f0bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f0b f0bVar = this.b;
        switch (b) {
            case 0:
                f0bVar.invalidate();
                gl.d3(new c0b(f0bVar, (byte) 1));
                return;
            default:
                e0b e0bVar = f0bVar.e;
                if (e0bVar != null) {
                    f0bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((qt8) e0bVar).b;
                    RectF rectF = ProfileActivity.Z6;
                    profileActivity.r.setTranslationX(profileActivity.f2(profileActivity.B6, profileActivity.D6));
                    profileActivity.r.setTranslationY(profileActivity.g2(profileActivity.E6));
                    return;
                }
                return;
        }
    }
}
