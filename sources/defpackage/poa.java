package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class poa implements View.OnClickListener {
    public final byte a;
    public final qsa b;

    public poa(qsa qsaVar, byte b) {
        this.a = b;
        this.b = qsaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        qsa qsaVar = this.b;
        switch (b) {
            case 0:
                int closestTab = qsaVar.getClosestTab();
                s06 K = s06.K(qsaVar.y1, view);
                K.Q = false;
                if (qsaVar.M(closestTab, new iv8(K, (byte) 15))) {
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
                iva ivaVar = qsaVar.J;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ivaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (qsaVar.M(qsaVar.getClosestTab(), new r89(qsaVar, (byte) 10))) {
                    ivaVar.U(null, null);
                    return;
                }
                return;
            case 2:
                qsaVar.F(true);
                return;
            case 3:
                if (qsaVar.t0.getAlpha() >= 0.1f) {
                    lpa lpaVar = qsaVar.b0;
                    if (lpaVar != null && lpaVar.h()) {
                        lpaVar.j();
                    }
                    ppa ppaVar = qsaVar.c0;
                    if (ppaVar != null && ppaVar.f) {
                        qsaVar.v1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                e eVar = qsaVar.y1;
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                ulb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
