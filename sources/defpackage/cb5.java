package defpackage;

import android.content.SharedPreferences;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;
public final class cb5 implements fy0 {
    public final ed5 a;

    public cb5(ed5 ed5Var) {
        this.a = ed5Var;
    }

    @Override
    public final void a() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        ed5 ed5Var = this.a;
        if (ed5Var.v3 == 6) {
            SharedPreferences e1 = zg7.e1();
            if (!e1.getBoolean("reminderhint", false)) {
                e1.edit().putBoolean("reminderhint", true).commit();
                if (ed5Var.c2 == null) {
                    gk5 gk5Var = new gk5(ed5Var.getContext(), 8);
                    ed5Var.c2 = gk5Var;
                    gk5Var.setAlpha(0.0f);
                    ed5Var.c2.setVisibility(4);
                    ed5Var.c2.setShowingDuration(4000L);
                    ed5Var.b.addView(ed5Var.c2, tye.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                    ed5Var.c2.setText(pf6.M0(2131743076, null));
                    ed5Var.c2.b();
                }
                ed5Var.c2.setExtraTranslationY(-ol.m);
                ed5Var.c2.c(ed5Var.r1);
            }
        }
    }

    @Override
    public final boolean b() {
        return true;
    }
}
