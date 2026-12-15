package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class qoa implements View.OnClickListener {
    public final byte a;
    public final rsa b;

    public qoa(rsa rsaVar, byte b) {
        this.a = b;
        this.b = rsaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rsa rsaVar = this.b;
        switch (b) {
            case 0:
                int closestTab = rsaVar.getClosestTab();
                t06 K = t06.K(rsaVar.y1, view);
                K.Q = false;
                if (rsaVar.M(closestTab, new jv8(K, (byte) 15))) {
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
                jva jvaVar = rsaVar.J;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = jvaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (rsaVar.M(rsaVar.getClosestTab(), new s89(rsaVar, (byte) 10))) {
                    jvaVar.U(null, null);
                    return;
                }
                return;
            case 2:
                rsaVar.F(true);
                return;
            case 3:
                if (rsaVar.t0.getAlpha() >= 0.1f) {
                    mpa mpaVar = rsaVar.b0;
                    if (mpaVar != null && mpaVar.h()) {
                        mpaVar.j();
                    }
                    qpa qpaVar = rsaVar.c0;
                    if (qpaVar != null && qpaVar.f) {
                        rsaVar.v1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                e eVar = rsaVar.y1;
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                xlb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
