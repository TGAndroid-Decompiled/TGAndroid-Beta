package defpackage;

import android.content.SharedPreferences;
import android.view.TextureView;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;
public final class gc5 implements ny0, jj8 {
    public final rd5 a;

    public gc5(rd5 rd5Var) {
        this.a = rd5Var;
    }

    @Override
    public final TextureView V() {
        return null;
    }

    @Override
    public final void a() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        rd5 rd5Var = this.a;
        if (rd5Var.y3 == 6) {
            SharedPreferences g1 = gg7.g1();
            if (!g1.getBoolean("reminderhint", false)) {
                g1.edit().putBoolean("reminderhint", true).commit();
                if (rd5Var.f2 == null) {
                    xj5 xj5Var = new xj5(rd5Var.getContext(), 8);
                    rd5Var.f2 = xj5Var;
                    xj5Var.setAlpha(0.0f);
                    rd5Var.f2.setVisibility(4);
                    rd5Var.f2.setShowingDuration(4000L);
                    rd5Var.b.addView(rd5Var.f2, g2i.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                    rd5Var.f2.setText(rf6.M0(2131742846, null));
                    rd5Var.f2.b();
                }
                rd5Var.f2.setExtraTranslationY(-pm.m);
                rd5Var.f2.c(rd5Var.u1);
            }
        }
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final void h0(z77 z77Var) {
        this.a.b.invalidate();
    }

    @Override
    public final void p(z77 z77Var) {
        rd5 rd5Var = this.a;
        rd5Var.I1.P0(true);
        rd5Var.U3.f.p0(pm.M(13.0f), pm.M(13.0f), 0, 0);
        rd5Var.b.invalidate();
    }
}
