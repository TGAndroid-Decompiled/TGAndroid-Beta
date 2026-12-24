package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class gya implements View.OnClickListener {
    public final byte a;
    public final a2b b;

    public gya(a2b a2bVar, byte b) {
        this.a = b;
        this.b = a2bVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        a2b a2bVar = this.b;
        switch (b) {
            case 0:
                int closestTab = a2bVar.getClosestTab();
                g76 K = g76.K(a2bVar.k1, view);
                K.Q = false;
                if (a2bVar.M(closestTab, new dw8(K, (byte) 18))) {
                    if (closestTab != 13 && closestTab != 11) {
                        K.q0 = true;
                    } else {
                        K.d0(0.0f, -cn.M(52.0f));
                    }
                    K.s = (short) 0;
                    K.c0();
                    return;
                }
                return;
            case 1:
                c5b c5bVar = a2bVar.h;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = c5bVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (a2bVar.M(a2bVar.getClosestTab(), new zp8(a2bVar, (byte) 19))) {
                    c5bVar.U(null, null);
                    return;
                }
                return;
            case 2:
                a2bVar.E(true);
                return;
            case 3:
                if (a2bVar.h0.getAlpha() >= 0.1f) {
                    dza dzaVar = a2bVar.O;
                    if (dzaVar != null && dzaVar.h()) {
                        dzaVar.j();
                    }
                    gza gzaVar = a2bVar.P;
                    if (gzaVar != null && gzaVar.f) {
                        a2bVar.w1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                e eVar = a2bVar.k1;
                eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                svb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
