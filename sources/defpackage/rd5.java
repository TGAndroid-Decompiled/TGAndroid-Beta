package defpackage;

import android.content.SharedPreferences;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;
public final class rd5 implements qy0 {
    public final sf5 a;

    public rd5(sf5 sf5Var) {
        this.a = sf5Var;
    }

    @Override
    public final void a() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        sf5 sf5Var = this.a;
        if (sf5Var.v3 == 6) {
            SharedPreferences e1 = ij7.e1();
            if (!e1.getBoolean("reminderhint", false)) {
                e1.edit().putBoolean("reminderhint", true).commit();
                if (sf5Var.c2 == null) {
                    tm5 tm5Var = new tm5(sf5Var.getContext(), 8);
                    sf5Var.c2 = tm5Var;
                    tm5Var.setAlpha(0.0f);
                    sf5Var.c2.setVisibility(4);
                    sf5Var.c2.setShowingDuration(4000L);
                    sf5Var.b.addView(sf5Var.c2, x2f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                    sf5Var.c2.setText(fi6.M0(2131742992, null));
                    sf5Var.c2.b();
                }
                sf5Var.c2.setExtraTranslationY(-bm.m);
                sf5Var.c2.c(sf5Var.r1);
            }
        }
    }

    @Override
    public final boolean b() {
        return true;
    }
}
