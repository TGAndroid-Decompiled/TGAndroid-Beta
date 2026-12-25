package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class fxa implements View.OnClickListener {
    public final byte a;
    public final a1b b;

    public fxa(a1b a1bVar, byte b) {
        this.a = b;
        this.b = a1bVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        a1b a1bVar = this.b;
        switch (b) {
            case 0:
                int closestTab = a1bVar.getClosestTab();
                d76 K = d76.K(a1bVar.k1, view);
                K.Q = false;
                if (a1bVar.M(closestTab, new dv8(K, (byte) 18))) {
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
                c4b c4bVar = a1bVar.h;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = c4bVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (a1bVar.M(a1bVar.getClosestTab(), new ap8(a1bVar, (byte) 19))) {
                    c4bVar.U(null, null);
                    return;
                }
                return;
            case 2:
                a1bVar.E(true);
                return;
            case 3:
                if (a1bVar.h0.getAlpha() >= 0.1f) {
                    dya dyaVar = a1bVar.O;
                    if (dyaVar != null && dyaVar.h()) {
                        dyaVar.j();
                    }
                    gya gyaVar = a1bVar.P;
                    if (gyaVar != null && gyaVar.f) {
                        a1bVar.w1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                e eVar = a1bVar.k1;
                eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                uub.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
