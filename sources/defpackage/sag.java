package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;
public final class sag extends csf {
    public final byte a;
    public final uag b;

    public sag(uag uagVar, byte b) {
        this.a = b;
        this.b = uagVar;
    }

    @Override
    public final void c() {
        View view;
        byte b = this.a;
        uag uagVar = this.b;
        switch (b) {
            case 0:
                if (uagVar.o && (view = uagVar.g) != null) {
                    view.setTranslationY(0.0f);
                    uagVar.d.setTranslationY(0.0f);
                }
                uagVar.d.setVisibility(8);
                uagVar.d.setTransitioning(false);
                uagVar.s = null;
                e17 e17Var = uagVar.k;
                if (e17Var != null) {
                    e17Var.n(uagVar.j);
                    uagVar.j = null;
                    uagVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = uagVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = fqf.a;
                    vpf.c(actionBarOverlayLayout);
                    return;
                }
                return;
            default:
                uagVar.s = null;
                uagVar.d.requestLayout();
                return;
        }
    }
}
