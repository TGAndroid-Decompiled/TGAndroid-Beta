package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class eka implements View.OnClickListener {
    public final byte a;
    public final foa b;

    public eka(foa foaVar, byte b) {
        this.a = b;
        this.b = foaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        foa foaVar = this.b;
        switch (b) {
            case 0:
                sqa sqaVar = foaVar.J;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = sqaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (foaVar.K(foaVar.getClosestTab(), new xm8(foaVar, (byte) 14))) {
                    sqaVar.U(null, null);
                    return;
                }
                return;
            case 1:
                foaVar.E(true);
                return;
            case 2:
                fla flaVar = foaVar.c0;
                cla claVar = foaVar.b0;
                if (foaVar.t0.getAlpha() >= 0.1f) {
                    if (claVar != null && claVar.g()) {
                        claVar.i();
                    }
                    if (flaVar != null && flaVar.f) {
                        eoa t1 = foaVar.t1(foaVar.s1(foaVar.getClosestTab()));
                        zma P = foaVar.P(t1.a);
                        if (P != null) {
                            flaVar.setReorderingAlbums(false);
                            jla jlaVar = P.h;
                            for (int i = 0; i < jlaVar.getChildCount(); i++) {
                                View childAt = jlaVar.getChildAt(i);
                                if (childAt instanceof joa) {
                                    ((joa) childAt).l(false, true);
                                }
                            }
                            doa doaVar = t1.c;
                            if (doaVar != null && doaVar.y) {
                                doaVar.y = false;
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
                e eVar = foaVar.y1;
                eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                vgb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
            default:
                int closestTab = foaVar.getClosestTab();
                hx5 K = hx5.K(foaVar.y1, view);
                K.O = false;
                if (foaVar.K(closestTab, new jc9(K, (byte) 11))) {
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
