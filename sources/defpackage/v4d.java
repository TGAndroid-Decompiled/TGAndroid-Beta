package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;
public final class v4d extends fmc {
    public final byte a;
    public final x4d b;

    public v4d(x4d x4dVar, byte b) {
        this.a = b;
        this.b = x4dVar;
    }

    @Override
    public final void c() {
        View view;
        byte b = this.a;
        x4d x4dVar = this.b;
        switch (b) {
            case 0:
                if (x4dVar.o && (view = x4dVar.g) != null) {
                    view.setTranslationY(0.0f);
                    x4dVar.d.setTranslationY(0.0f);
                }
                x4dVar.d.setVisibility(8);
                x4dVar.d.setTransitioning(false);
                x4dVar.s = null;
                nz6 nz6Var = x4dVar.k;
                if (nz6Var != null) {
                    nz6Var.s(x4dVar.j);
                    x4dVar.j = null;
                    x4dVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = x4dVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = lkc.a;
                    bkc.c(actionBarOverlayLayout);
                    return;
                }
                return;
            default:
                x4dVar.s = null;
                x4dVar.d.requestLayout();
                return;
        }
    }
}
