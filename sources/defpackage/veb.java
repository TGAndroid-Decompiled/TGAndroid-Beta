package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class veb implements Runnable {
    public final byte a;
    public final yeb b;

    public veb(yeb yebVar, byte b) {
        this.a = b;
        this.b = yebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yeb yebVar = this.b;
        switch (b) {
            case 0:
                yebVar.invalidate();
                cn.g3(new veb(yebVar, (byte) 1));
                return;
            default:
                xeb xebVar = yebVar.e;
                if (xebVar != null) {
                    yebVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((g69) xebVar).b;
                    RectF rectF = ProfileActivity.o7;
                    profileActivity.r.setTranslationX(profileActivity.u2(profileActivity.Q6, profileActivity.S6));
                    profileActivity.r.setTranslationY(profileActivity.v2(profileActivity.T6));
                    return;
                }
                return;
        }
    }
}
