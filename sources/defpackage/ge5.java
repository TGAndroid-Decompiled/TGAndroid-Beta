package defpackage;

import android.content.SharedPreferences;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;
public final class ge5 implements my0 {
    public final jg5 a;

    public ge5(jg5 jg5Var) {
        this.a = jg5Var;
    }

    @Override
    public final void a() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        jg5 jg5Var = this.a;
        if (jg5Var.v3 == 6) {
            SharedPreferences e1 = pk7.e1();
            if (!e1.getBoolean("reminderhint", false)) {
                e1.edit().putBoolean("reminderhint", true).commit();
                if (jg5Var.c2 == null) {
                    jn5 jn5Var = new jn5(jg5Var.getContext(), 8);
                    jg5Var.c2 = jn5Var;
                    jn5Var.setAlpha(0.0f);
                    jg5Var.c2.setVisibility(4);
                    jg5Var.c2.setShowingDuration(4000L);
                    jg5Var.b.addView(jg5Var.c2, n6f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                    jg5Var.c2.setText(wi6.M0(2131742911, null));
                    jg5Var.c2.b();
                }
                jg5Var.c2.setExtraTranslationY(-bm.m);
                jg5Var.c2.c(jg5Var.r1);
            }
        }
    }

    @Override
    public final boolean b() {
        return true;
    }
}
