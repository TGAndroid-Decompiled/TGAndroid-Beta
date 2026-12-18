package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;
public final class end extends x3d {
    public final byte a;
    public final gnd b;

    public end(gnd gndVar, byte b) {
        this.a = b;
        this.b = gndVar;
    }

    @Override
    public final void c() {
        View view;
        byte b = this.a;
        gnd gndVar = this.b;
        switch (b) {
            case 0:
                if (gndVar.o && (view = gndVar.g) != null) {
                    view.setTranslationY(0.0f);
                    gndVar.d.setTranslationY(0.0f);
                }
                gndVar.d.setVisibility(8);
                gndVar.d.setTransitioning(false);
                gndVar.s = null;
                yk2 yk2Var = gndVar.k;
                if (yk2Var != null) {
                    yk2Var.N(gndVar.j);
                    gndVar.j = null;
                    gndVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = gndVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = c2d.a;
                    s1d.c(actionBarOverlayLayout);
                    return;
                }
                return;
            default:
                gndVar.s = null;
                gndVar.d.requestLayout();
                return;
        }
    }
}
