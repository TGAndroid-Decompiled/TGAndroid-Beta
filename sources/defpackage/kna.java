package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class kna implements View.OnClickListener {
    public final byte a;
    public final kra b;

    public kna(kra kraVar, byte b) {
        this.a = b;
        this.b = kraVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        kra kraVar = this.b;
        switch (b) {
            case 0:
                int closestTab = kraVar.getClosestTab();
                wz5 K = wz5.K(kraVar.y1, view);
                K.Q = false;
                if (kraVar.M(closestTab, new sm9(K, (byte) 9))) {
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
                eua euaVar = kraVar.J;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = euaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (kraVar.M(kraVar.getClosestTab(), new dk9(kraVar, (byte) 7))) {
                    euaVar.U(null, null);
                    return;
                }
                return;
            case 2:
                kraVar.F(true);
                return;
            case 3:
                if (kraVar.t0.getAlpha() >= 0.1f) {
                    goa goaVar = kraVar.b0;
                    if (goaVar != null && goaVar.h()) {
                        goaVar.j();
                    }
                    koa koaVar = kraVar.c0;
                    if (koaVar != null && koaVar.f) {
                        kraVar.v1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                e eVar = kraVar.y1;
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                gkb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
