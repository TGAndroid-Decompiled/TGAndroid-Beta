package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class uxa implements Runnable {
    public final byte a;
    public final xxa b;

    public uxa(xxa xxaVar, byte b) {
        this.a = b;
        this.b = xxaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xxa xxaVar = this.b;
        switch (b) {
            case 0:
                xxaVar.invalidate();
                gl.d3(new uxa(xxaVar, (byte) 1));
                return;
            default:
                wxa wxaVar = xxaVar.e;
                if (wxaVar != null) {
                    xxaVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((hr8) wxaVar).b;
                    RectF rectF = ProfileActivity.Z6;
                    profileActivity.r.setTranslationX(profileActivity.f2(profileActivity.B6, profileActivity.D6));
                    profileActivity.r.setTranslationY(profileActivity.g2(profileActivity.E6));
                    return;
                }
                return;
        }
    }
}
