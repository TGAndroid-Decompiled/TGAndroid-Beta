package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class pqa implements View.OnClickListener {
    public final byte a;
    public final kua b;

    public pqa(kua kuaVar, byte b) {
        this.a = b;
        this.b = kuaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        kua kuaVar = this.b;
        switch (b) {
            case 0:
                int closestTab = kuaVar.getClosestTab();
                g16 K = g16.K(kuaVar.h1, view);
                K.Q = false;
                if (kuaVar.M(closestTab, new hm8(K, (byte) 18))) {
                    if (closestTab != 13 && closestTab != 11) {
                        K.q0 = true;
                    } else {
                        K.d0(0.0f, -bm.M(52.0f));
                    }
                    K.s = (short) 0;
                    K.c0();
                    return;
                }
                return;
            case 1:
                kxa kxaVar = kuaVar.h;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = kxaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (kuaVar.M(kuaVar.getClosestTab(), new k59(kuaVar, (byte) 11))) {
                    kxaVar.U(null, null);
                    return;
                }
                return;
            case 2:
                kuaVar.E(true);
                return;
            case 3:
                if (kuaVar.e0.getAlpha() >= 0.1f) {
                    mra mraVar = kuaVar.L;
                    if (mraVar != null && mraVar.h()) {
                        mraVar.j();
                    }
                    pra praVar = kuaVar.M;
                    if (praVar != null && praVar.f) {
                        kuaVar.w1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                e eVar = kuaVar.h1;
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                xnb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
