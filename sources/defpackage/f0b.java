package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class f0b implements Runnable {
    public final byte a;
    public final i0b b;

    public f0b(i0b i0bVar, byte b) {
        this.a = b;
        this.b = i0bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i0b i0bVar = this.b;
        switch (b) {
            case 0:
                i0bVar.invalidate();
                gl.d3(new f0b(i0bVar, (byte) 1));
                return;
            default:
                h0b h0bVar = i0bVar.e;
                if (h0bVar != null) {
                    i0bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((tt8) h0bVar).b;
                    RectF rectF = ProfileActivity.Z6;
                    profileActivity.r.setTranslationX(profileActivity.f2(profileActivity.B6, profileActivity.D6));
                    profileActivity.r.setTranslationY(profileActivity.g2(profileActivity.E6));
                    return;
                }
                return;
        }
    }
}
