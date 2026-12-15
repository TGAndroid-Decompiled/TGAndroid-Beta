package defpackage;

import android.content.SharedPreferences;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;
public final class td5 implements qy0 {
    public final uf5 a;

    public td5(uf5 uf5Var) {
        this.a = uf5Var;
    }

    @Override
    public final void a() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        uf5 uf5Var = this.a;
        if (uf5Var.v3 == 6) {
            SharedPreferences e1 = lj7.e1();
            if (!e1.getBoolean("reminderhint", false)) {
                e1.edit().putBoolean("reminderhint", true).commit();
                if (uf5Var.c2 == null) {
                    vm5 vm5Var = new vm5(uf5Var.getContext(), 8);
                    uf5Var.c2 = vm5Var;
                    vm5Var.setAlpha(0.0f);
                    uf5Var.c2.setVisibility(4);
                    uf5Var.c2.setShowingDuration(4000L);
                    uf5Var.b.addView(uf5Var.c2, h3f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                    uf5Var.c2.setText(hi6.M0(2131742992, null));
                    uf5Var.c2.b();
                }
                uf5Var.c2.setExtraTranslationY(-bm.m);
                uf5Var.c2.c(uf5Var.r1);
            }
        }
    }

    @Override
    public final boolean b() {
        return true;
    }
}
