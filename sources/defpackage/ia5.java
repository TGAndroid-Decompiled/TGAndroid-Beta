package defpackage;

import android.content.SharedPreferences;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;
public final class ia5 implements tx0 {
    public final jc5 a;

    public ia5(jc5 jc5Var) {
        this.a = jc5Var;
    }

    @Override
    public final void a() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        jc5 jc5Var = this.a;
        if (jc5Var.v3 == 6) {
            SharedPreferences e1 = fg7.e1();
            if (!e1.getBoolean("reminderhint", false)) {
                e1.edit().putBoolean("reminderhint", true).commit();
                if (jc5Var.c2 == null) {
                    mj5 mj5Var = new mj5(jc5Var.getContext(), 8);
                    jc5Var.c2 = mj5Var;
                    mj5Var.setAlpha(0.0f);
                    jc5Var.c2.setVisibility(4);
                    jc5Var.c2.setShowingDuration(4000L);
                    jc5Var.b.addView(jc5Var.c2, uxe.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                    jc5Var.c2.setText(ve6.M0(2131743082, null));
                    jc5Var.c2.b();
                }
                jc5Var.c2.setExtraTranslationY(-gl.m);
                jc5Var.c2.c(jc5Var.r1);
            }
        }
    }

    @Override
    public final boolean b() {
        return true;
    }
}
