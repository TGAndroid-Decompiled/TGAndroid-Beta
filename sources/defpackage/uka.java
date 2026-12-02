package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class uka implements View.OnClickListener {
    public final byte a;
    public final uoa b;

    public uka(uoa uoaVar, byte b) {
        this.a = b;
        this.b = uoaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        uoa uoaVar = this.b;
        switch (b) {
            case 0:
                ira iraVar = uoaVar.J;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = iraVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (uoaVar.K(uoaVar.getClosestTab(), new yc9(uoaVar, (byte) 8))) {
                    iraVar.U(null, null);
                    return;
                }
                return;
            case 1:
                uoaVar.E(true);
                return;
            case 2:
                ula ulaVar = uoaVar.c0;
                rla rlaVar = uoaVar.b0;
                if (uoaVar.t0.getAlpha() >= 0.1f) {
                    if (rlaVar != null && rlaVar.g()) {
                        rlaVar.i();
                    }
                    if (ulaVar != null && ulaVar.f) {
                        toa t1 = uoaVar.t1(uoaVar.s1(uoaVar.getClosestTab()));
                        ona P = uoaVar.P(t1.a);
                        if (P != null) {
                            ulaVar.setReorderingAlbums(false);
                            yla ylaVar = P.h;
                            for (int i = 0; i < ylaVar.getChildCount(); i++) {
                                View childAt = ylaVar.getChildAt(i);
                                if (childAt instanceof yoa) {
                                    ((yoa) childAt).l(false, true);
                                }
                            }
                            soa soaVar = t1.c;
                            if (soaVar != null && soaVar.y) {
                                soaVar.y = false;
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
                e eVar = uoaVar.y1;
                eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                ohb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
            default:
                int closestTab = uoaVar.getClosestTab();
                cy5 K = cy5.K(uoaVar.y1, view);
                K.O = false;
                if (uoaVar.K(closestTab, new yt8(K, (byte) 16))) {
                    if (closestTab != 13 && closestTab != 11) {
                        K.j0 = true;
                    } else {
                        K.d0(0.0f, -ol.M(52.0f));
                    }
                    K.s = (short) 0;
                    K.c0();
                    return;
                }
                return;
        }
    }
}
