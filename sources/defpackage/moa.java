package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class moa implements View.OnClickListener {
    public final byte a;
    public final nsa b;

    public moa(nsa nsaVar, byte b) {
        this.a = b;
        this.b = nsaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        nsa nsaVar = this.b;
        switch (b) {
            case 0:
                int closestTab = nsaVar.getClosestTab();
                q06 K = q06.K(nsaVar.y1, view);
                K.Q = false;
                if (nsaVar.M(closestTab, new fv8(K, (byte) 15))) {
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
                fva fvaVar = nsaVar.J;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = fvaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (nsaVar.M(nsaVar.getClosestTab(), new o89(nsaVar, (byte) 10))) {
                    fvaVar.U(null, null);
                    return;
                }
                return;
            case 2:
                nsaVar.F(true);
                return;
            case 3:
                if (nsaVar.t0.getAlpha() >= 0.1f) {
                    ipa ipaVar = nsaVar.b0;
                    if (ipaVar != null && ipaVar.h()) {
                        ipaVar.j();
                    }
                    mpa mpaVar = nsaVar.c0;
                    if (mpaVar != null && mpaVar.f) {
                        nsaVar.v1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                e eVar = nsaVar.y1;
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                nlb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
