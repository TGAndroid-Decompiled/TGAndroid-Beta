package defpackage;

import android.content.SharedPreferences;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;
public final class k95 implements ix0 {
    public final lb5 a;

    public k95(lb5 lb5Var) {
        this.a = lb5Var;
    }

    @Override
    public final void w() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        lb5 lb5Var = this.a;
        if (lb5Var.z3 == 6) {
            SharedPreferences e1 = ef7.e1();
            if (!e1.getBoolean("reminderhint", false)) {
                e1.edit().putBoolean("reminderhint", true).commit();
                if (lb5Var.g2 == null) {
                    oi5 oi5Var = new oi5(lb5Var.getContext(), 8);
                    lb5Var.g2 = oi5Var;
                    oi5Var.setAlpha(0.0f);
                    lb5Var.g2.setVisibility(4);
                    lb5Var.g2.setShowingDuration(4000L);
                    lb5Var.b.addView(lb5Var.g2, rwe.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                    lb5Var.g2.setText(xd6.M0(2131743082, null));
                    lb5Var.g2.b();
                }
                lb5Var.g2.setExtraTranslationY(-hl.m);
                lb5Var.g2.c(lb5Var.v1);
            }
        }
    }

    @Override
    public final boolean x() {
        return true;
    }
}
