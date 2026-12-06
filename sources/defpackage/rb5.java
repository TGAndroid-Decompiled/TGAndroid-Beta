package defpackage;

import android.content.SharedPreferences;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;
public final class rb5 implements ly0 {
    public final td5 a;

    public rb5(td5 td5Var) {
        this.a = td5Var;
    }

    @Override
    public final void a() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        td5 td5Var = this.a;
        if (td5Var.v3 == 6) {
            SharedPreferences e1 = qh7.e1();
            if (!e1.getBoolean("reminderhint", false)) {
                e1.edit().putBoolean("reminderhint", true).commit();
                if (td5Var.c2 == null) {
                    vk5 vk5Var = new vk5(td5Var.getContext(), 8);
                    td5Var.c2 = vk5Var;
                    vk5Var.setAlpha(0.0f);
                    td5Var.c2.setVisibility(4);
                    td5Var.c2.setShowingDuration(4000L);
                    td5Var.b.addView(td5Var.c2, n0f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                    td5Var.c2.setText(fg6.M0(2131743032, null));
                    td5Var.c2.b();
                }
                td5Var.c2.setExtraTranslationY(-ul.m);
                td5Var.c2.c(td5Var.r1);
            }
        }
    }

    @Override
    public final boolean b() {
        return true;
    }
}
