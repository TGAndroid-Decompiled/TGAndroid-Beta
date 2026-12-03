package defpackage;

import android.content.SharedPreferences;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;
public final class db5 implements gy0 {
    public final fd5 a;

    public db5(fd5 fd5Var) {
        this.a = fd5Var;
    }

    @Override
    public final void a() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        fd5 fd5Var = this.a;
        if (fd5Var.v3 == 6) {
            SharedPreferences e1 = ah7.e1();
            if (!e1.getBoolean("reminderhint", false)) {
                e1.edit().putBoolean("reminderhint", true).commit();
                if (fd5Var.c2 == null) {
                    hk5 hk5Var = new hk5(fd5Var.getContext(), 8);
                    fd5Var.c2 = hk5Var;
                    hk5Var.setAlpha(0.0f);
                    fd5Var.c2.setVisibility(4);
                    fd5Var.c2.setShowingDuration(4000L);
                    fd5Var.b.addView(fd5Var.c2, sye.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                    fd5Var.c2.setText(qf6.M0(2131743073, null));
                    fd5Var.c2.b();
                }
                fd5Var.c2.setExtraTranslationY(-pl.m);
                fd5Var.c2.c(fd5Var.r1);
            }
        }
    }

    @Override
    public final boolean b() {
        return true;
    }
}
