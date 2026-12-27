package defpackage;

import android.content.SharedPreferences;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;
public final class nj5 implements yz0 {
    public final pl5 a;

    public nj5(pl5 pl5Var) {
        this.a = pl5Var;
    }

    @Override
    public final void a() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        pl5 pl5Var = this.a;
        if (pl5Var.y3 == 6) {
            SharedPreferences g1 = kq7.g1();
            if (!g1.getBoolean("reminderhint", false)) {
                g1.edit().putBoolean("reminderhint", true).commit();
                if (pl5Var.f2 == null) {
                    os5 os5Var = new os5(pl5Var.getContext(), 8);
                    pl5Var.f2 = os5Var;
                    os5Var.setAlpha(0.0f);
                    pl5Var.f2.setVisibility(4);
                    pl5Var.f2.setShowingDuration(4000L);
                    pl5Var.b.addView(pl5Var.f2, tzg.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                    pl5Var.f2.setText(qo6.M0(2131742883, null));
                    pl5Var.f2.b();
                }
                pl5Var.f2.setExtraTranslationY(-an.m);
                pl5Var.f2.c(pl5Var.u1);
            }
        }
    }

    @Override
    public final boolean b() {
        return true;
    }
}
