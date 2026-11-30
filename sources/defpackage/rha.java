package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class rha implements View.OnClickListener {
    public final byte a;
    public final sla b;

    public rha(sla slaVar, byte b) {
        this.a = b;
        this.b = slaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        sla slaVar = this.b;
        switch (b) {
            case 0:
                doa doaVar = slaVar.J;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = doaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (slaVar.K(slaVar.getClosestTab(), new us8(slaVar, (byte) 14))) {
                    doaVar.U(null, null);
                    return;
                }
                return;
            case 1:
                slaVar.E(true);
                return;
            case 2:
                tia tiaVar = slaVar.c0;
                pia piaVar = slaVar.b0;
                if (slaVar.t0.getAlpha() >= 0.1f) {
                    if (piaVar != null && piaVar.g()) {
                        piaVar.i();
                    }
                    if (tiaVar != null && tiaVar.f) {
                        rla t1 = slaVar.t1(slaVar.s1(slaVar.getClosestTab()));
                        nka P = slaVar.P(t1.a);
                        if (P != null) {
                            tiaVar.setReorderingAlbums(false);
                            xia xiaVar = P.h;
                            for (int i = 0; i < xiaVar.getChildCount(); i++) {
                                View childAt = xiaVar.getChildAt(i);
                                if (childAt instanceof vla) {
                                    ((vla) childAt).l(false, true);
                                }
                            }
                            qla qlaVar = t1.c;
                            if (qlaVar != null && qlaVar.y) {
                                qlaVar.y = false;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                e eVar = slaVar.y1;
                eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                jeb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
            default:
                int closestTab = slaVar.getClosestTab();
                gv5 K = gv5.K(slaVar.y1, view);
                K.O = false;
                if (slaVar.K(closestTab, new gh9(K, (byte) 9))) {
                    if (closestTab != 13 && closestTab != 11) {
                        K.j0 = true;
                    } else {
                        K.d0(0.0f, -gl.M(52.0f));
                    }
                    K.s = (short) 0;
                    K.c0();
                    return;
                }
                return;
        }
    }
}
