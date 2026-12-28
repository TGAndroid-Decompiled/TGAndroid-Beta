package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class nna implements View.OnClickListener {
    public final byte a;
    public final uqa b;

    public nna(uqa uqaVar, byte b) {
        this.a = b;
        this.b = uqaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        uqa uqaVar = this.b;
        switch (b) {
            case 0:
                uqaVar.E(true);
                return;
            case 1:
                if (uqaVar.h0.getAlpha() >= 0.1f) {
                    loa loaVar = uqaVar.O;
                    if (loaVar != null && loaVar.h()) {
                        loaVar.j();
                    }
                    noa noaVar = uqaVar.P;
                    if (noaVar != null && noaVar.f) {
                        uqaVar.x1(true);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                e eVar = uqaVar.k1;
                eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                xjb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
            case 3:
                int closestTab = uqaVar.getClosestTab();
                g16 K = g16.K(uqaVar.k1, view);
                K.Q = false;
                if (uqaVar.M(closestTab, new ph8(K, (byte) 18))) {
                    if (closestTab != 13 && closestTab != 11) {
                        K.q0 = true;
                    } else {
                        K.d0(0.0f, -nm.M(52.0f));
                    }
                    K.s = (short) 0;
                    K.c0();
                    return;
                }
                return;
            default:
                tta ttaVar = uqaVar.h;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ttaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (uqaVar.M(uqaVar.getClosestTab(), new toa(uqaVar))) {
                    ttaVar.U(null, null);
                    return;
                }
                return;
        }
    }
}
