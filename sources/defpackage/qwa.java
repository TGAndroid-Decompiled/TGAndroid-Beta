package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class qwa implements View.OnClickListener {
    public final byte a;
    public final m0b b;

    public qwa(m0b m0bVar, byte b) {
        this.a = b;
        this.b = m0bVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        m0b m0bVar = this.b;
        switch (b) {
            case 0:
                int closestTab = m0bVar.getClosestTab();
                y56 K = y56.K(m0bVar.i1, view);
                K.Q = false;
                if (m0bVar.L(closestTab, new it8(K, (byte) 17))) {
                    if (closestTab != 13 && closestTab != 11) {
                        K.q0 = true;
                    } else {
                        K.d0(0.0f, -cm.M(52.0f));
                    }
                    K.s = (short) 0;
                    K.c0();
                    return;
                }
                return;
            case 1:
                g3b g3bVar = m0bVar.h;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = g3bVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (m0bVar.L(m0bVar.getClosestTab(), new pf9(m0bVar, (byte) 10))) {
                    g3bVar.U(null, null);
                    return;
                }
                return;
            case 2:
                m0bVar.E(true);
                return;
            case 3:
                if (m0bVar.h0.getAlpha() >= 0.1f) {
                    mxa mxaVar = m0bVar.O;
                    if (mxaVar != null && mxaVar.h()) {
                        mxaVar.j();
                    }
                    pxa pxaVar = m0bVar.P;
                    if (pxaVar != null && pxaVar.f) {
                        m0bVar.v1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                e eVar = m0bVar.i1;
                eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                qtb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
