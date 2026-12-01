package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class g0b implements Runnable {
    public final byte a;
    public final j0b b;

    public g0b(j0b j0bVar, byte b) {
        this.a = b;
        this.b = j0bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j0b j0bVar = this.b;
        switch (b) {
            case 0:
                j0bVar.invalidate();
                gl.d3(new g0b(j0bVar, (byte) 1));
                return;
            default:
                i0b i0bVar = j0bVar.e;
                if (i0bVar != null) {
                    j0bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((ut8) i0bVar).b;
                    RectF rectF = ProfileActivity.Z6;
                    profileActivity.r.setTranslationX(profileActivity.g2(profileActivity.B6, profileActivity.D6));
                    profileActivity.r.setTranslationY(profileActivity.h2(profileActivity.E6));
                    return;
                }
                return;
        }
    }
}
