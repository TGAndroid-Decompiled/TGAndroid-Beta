package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;
public final class v9d extends uqc {
    public final byte a;
    public final x9d b;

    public v9d(x9d x9dVar, byte b) {
        this.a = b;
        this.b = x9dVar;
    }

    @Override
    public final void c() {
        View view;
        byte b = this.a;
        x9d x9dVar = this.b;
        switch (b) {
            case 0:
                if (x9dVar.o && (view = x9dVar.g) != null) {
                    view.setTranslationY(0.0f);
                    x9dVar.d.setTranslationY(0.0f);
                }
                x9dVar.d.setVisibility(8);
                x9dVar.d.setTransitioning(false);
                x9dVar.s = null;
                aj2 aj2Var = x9dVar.k;
                if (aj2Var != null) {
                    aj2Var.F(x9dVar.j);
                    x9dVar.j = null;
                    x9dVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = x9dVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = zoc.a;
                    poc.c(actionBarOverlayLayout);
                    return;
                }
                return;
            default:
                x9dVar.s = null;
                x9dVar.d.requestLayout();
                return;
        }
    }
}
