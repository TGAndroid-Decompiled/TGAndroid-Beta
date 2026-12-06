package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class v2b implements Runnable {
    public final byte a;
    public final y2b b;

    public v2b(y2b y2bVar, byte b) {
        this.a = b;
        this.b = y2bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y2b y2bVar = this.b;
        switch (b) {
            case 0:
                y2bVar.invalidate();
                ul.e3(new v2b(y2bVar, (byte) 1));
                return;
            default:
                x2b x2bVar = y2bVar.e;
                if (x2bVar != null) {
                    y2bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((xv8) x2bVar).b;
                    RectF rectF = ProfileActivity.s7;
                    profileActivity.r.setTranslationX(profileActivity.p2(profileActivity.U6, profileActivity.W6));
                    profileActivity.r.setTranslationY(profileActivity.q2(profileActivity.X6));
                    return;
                }
                return;
        }
    }
}
