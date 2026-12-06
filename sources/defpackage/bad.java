package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;
public final class bad extends brc {
    public final byte a;
    public final dad b;

    public bad(dad dadVar, byte b) {
        this.a = b;
        this.b = dadVar;
    }

    @Override
    public final void c() {
        View view;
        byte b = this.a;
        dad dadVar = this.b;
        switch (b) {
            case 0:
                if (dadVar.o && (view = dadVar.g) != null) {
                    view.setTranslationY(0.0f);
                    dadVar.d.setTranslationY(0.0f);
                }
                dadVar.d.setVisibility(8);
                dadVar.d.setTransitioning(false);
                dadVar.s = null;
                fj2 fj2Var = dadVar.k;
                if (fj2Var != null) {
                    fj2Var.C(dadVar.j);
                    dadVar.j = null;
                    dadVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = dadVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = gpc.a;
                    woc.c(actionBarOverlayLayout);
                    return;
                }
                return;
            default:
                dadVar.s = null;
                dadVar.d.requestLayout();
                return;
        }
    }
}
