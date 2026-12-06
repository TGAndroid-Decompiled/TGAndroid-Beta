package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class oma implements View.OnClickListener {
    public final byte a;
    public final oqa b;

    public oma(oqa oqaVar, byte b) {
        this.a = b;
        this.b = oqaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        oqa oqaVar = this.b;
        switch (b) {
            case 0:
                int closestTab = oqaVar.getClosestTab();
                sy5 K = sy5.K(oqaVar.y1, view);
                K.Q = false;
                if (oqaVar.M(closestTab, new cp8(K, (byte) 16))) {
                    if (closestTab != 13 && closestTab != 11) {
                        K.q0 = true;
                    } else {
                        K.d0(0.0f, -ul.M(52.0f));
                    }
                    K.s = (short) 0;
                    K.c0();
                    return;
                }
                return;
            case 1:
                hta htaVar = oqaVar.J;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = htaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (oqaVar.M(oqaVar.getClosestTab(), new sg9(oqaVar, (byte) 8))) {
                    htaVar.U(null, null);
                    return;
                }
                return;
            case 2:
                oqaVar.F(true);
                return;
            case 3:
                if (oqaVar.t0.getAlpha() >= 0.1f) {
                    mna mnaVar = oqaVar.b0;
                    if (mnaVar != null && mnaVar.h()) {
                        mnaVar.j();
                    }
                    pna pnaVar = oqaVar.c0;
                    if (pnaVar != null && pnaVar.f) {
                        oqaVar.v1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                e eVar = oqaVar.y1;
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                kjb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
