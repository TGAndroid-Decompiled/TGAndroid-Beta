package defpackage;

import android.content.SharedPreferences;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;
public final class ud5 implements qy0 {
    public final vf5 a;

    public ud5(vf5 vf5Var) {
        this.a = vf5Var;
    }

    @Override
    public final void a() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        vf5 vf5Var = this.a;
        if (vf5Var.v3 == 6) {
            SharedPreferences e1 = mj7.e1();
            if (!e1.getBoolean("reminderhint", false)) {
                e1.edit().putBoolean("reminderhint", true).commit();
                if (vf5Var.c2 == null) {
                    wm5 wm5Var = new wm5(vf5Var.getContext(), 8);
                    vf5Var.c2 = wm5Var;
                    wm5Var.setAlpha(0.0f);
                    vf5Var.c2.setVisibility(4);
                    vf5Var.c2.setShowingDuration(4000L);
                    vf5Var.b.addView(vf5Var.c2, j3f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                    vf5Var.c2.setText(ii6.M0(2131742992, null));
                    vf5Var.c2.b();
                }
                vf5Var.c2.setExtraTranslationY(-bm.m);
                vf5Var.c2.c(vf5Var.r1);
            }
        }
    }

    @Override
    public final boolean b() {
        return true;
    }
}
