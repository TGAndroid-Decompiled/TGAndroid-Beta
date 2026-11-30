package defpackage;

import android.content.SharedPreferences;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;
public final class g85 implements ix0 {
    public final ha5 a;

    public g85(ha5 ha5Var) {
        this.a = ha5Var;
    }

    @Override
    public final void x() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        ha5 ha5Var = this.a;
        if (ha5Var.z3 == 6) {
            SharedPreferences e1 = ce7.e1();
            if (!e1.getBoolean("reminderhint", false)) {
                e1.edit().putBoolean("reminderhint", true).commit();
                if (ha5Var.g2 == null) {
                    kh5 kh5Var = new kh5(ha5Var.getContext(), 8);
                    ha5Var.g2 = kh5Var;
                    kh5Var.setAlpha(0.0f);
                    ha5Var.g2.setVisibility(4);
                    ha5Var.g2.setShowingDuration(4000L);
                    ha5Var.b.addView(ha5Var.g2, que.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                    ha5Var.g2.setText(sc6.M0(2131743082, null));
                    ha5Var.g2.b();
                }
                ha5Var.g2.setExtraTranslationY(-gl.m);
                ha5Var.g2.c(ha5Var.v1);
            }
        }
    }

    @Override
    public final boolean y() {
        return true;
    }
}
