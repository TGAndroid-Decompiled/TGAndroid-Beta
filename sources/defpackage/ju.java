package defpackage;

import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.a;
import org.telegram.ui.l;
public final class ju implements Runnable {
    public final byte a;
    public final l b;

    public ju(l lVar, byte b) {
        this.a = b;
        this.b = lVar;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        l lVar = this.b;
        switch (b) {
            case 0:
                float currentProgress = 0.7f - lVar.l0.h0.getCurrentProgress();
                if (currentProgress > 0.0f) {
                    if (currentProgress < 0.25f) {
                        f = 0.01f;
                    } else {
                        f = 0.02f;
                    }
                    mb6 mb6Var = lVar.l0.h0;
                    mb6Var.a(true, mb6Var.getCurrentProgress() + f);
                    nm.i3(lVar.n0, 100L);
                    return;
                }
                return;
            case 1:
                nm.h3(new ju(lVar, (byte) 10));
                return;
            case 2:
                lVar.O.a(true);
                return;
            case 3:
                lVar.O.a(true);
                return;
            case 4:
                nm.h3(new ju(lVar, (byte) 10));
                return;
            case 5:
                lVar.a0();
                return;
            case 6:
                a aVar = lVar.k0;
                if (aVar != null) {
                    aVar.setLayerType(0, null);
                    lVar.d0 = (byte) 0;
                    lVar.K();
                    return;
                }
                return;
            case 7:
                lVar.f0();
                return;
            case 8:
                e T = LaunchActivity.T();
                if (T != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    T.showAsSheet(new vyf(new gu(lVar, (byte) 3)), obj);
                    return;
                }
                return;
            case 9:
                a aVar2 = lVar.k0;
                if (aVar2 != null && lVar.j0 != null) {
                    aVar2.setLayerType(0, null);
                    lVar.d0 = (byte) 0;
                    nm.x1(lVar.P.getCurrentFocus());
                    return;
                }
                return;
            case 10:
                lVar.d0();
                return;
            default:
                try {
                    if (lVar.j0.getParent() != null) {
                        ((WindowManager) lVar.P.getSystemService("window")).removeView(lVar.j0);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
        }
    }
}
