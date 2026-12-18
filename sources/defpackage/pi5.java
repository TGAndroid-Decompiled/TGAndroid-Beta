package defpackage;

import android.content.SharedPreferences;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;
public final class pi5 implements ez0 {
    public final rk5 a;

    public pi5(rk5 rk5Var) {
        this.a = rk5Var;
    }

    @Override
    public final void a() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        rk5 rk5Var = this.a;
        if (rk5Var.y3 == 6) {
            SharedPreferences e1 = ep7.e1();
            if (!e1.getBoolean("reminderhint", false)) {
                e1.edit().putBoolean("reminderhint", true).commit();
                if (rk5Var.f2 == null) {
                    qr5 qr5Var = new qr5(rk5Var.getContext(), 8);
                    rk5Var.f2 = qr5Var;
                    qr5Var.setAlpha(0.0f);
                    rk5Var.f2.setVisibility(4);
                    rk5Var.f2.setShowingDuration(4000L);
                    rk5Var.b.addView(rk5Var.f2, zdf.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                    rk5Var.f2.setText(on6.M0(2131742956, null));
                    rk5Var.f2.b();
                }
                rk5Var.f2.setExtraTranslationY(-cm.m);
                rk5Var.f2.c(rk5Var.u1);
            }
        }
    }

    @Override
    public final boolean b() {
        return true;
    }
}
