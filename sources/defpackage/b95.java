package defpackage;

import android.content.SharedPreferences;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;
public final class b95 implements hy0 {
    public final db5 a;

    public b95(db5 db5Var) {
        this.a = db5Var;
    }

    @Override
    public final void w() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        db5 db5Var = this.a;
        if (db5Var.z3 == 6) {
            SharedPreferences f1 = ye7.f1();
            if (!f1.getBoolean("reminderhint", false)) {
                f1.edit().putBoolean("reminderhint", true).commit();
                if (db5Var.g2 == null) {
                    fi5 fi5Var = new fi5(db5Var.getContext(), 8);
                    db5Var.g2 = fi5Var;
                    fi5Var.setAlpha(0.0f);
                    db5Var.g2.setVisibility(4);
                    db5Var.g2.setShowingDuration(4000L);
                    db5Var.b.addView(db5Var.g2, dve.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                    db5Var.g2.setText(nd6.M0(2131743058, null));
                    db5Var.g2.b();
                }
                db5Var.g2.setExtraTranslationY(-hm.m);
                db5Var.g2.c(db5Var.v1);
            }
        }
    }

    @Override
    public final boolean x() {
        return true;
    }
}
