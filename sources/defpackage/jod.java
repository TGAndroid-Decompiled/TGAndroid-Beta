package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;
public final class jod extends w4d {
    public final byte a;
    public final lod b;

    public jod(lod lodVar, byte b) {
        this.a = b;
        this.b = lodVar;
    }

    @Override
    public final void c() {
        View view;
        byte b = this.a;
        lod lodVar = this.b;
        switch (b) {
            case 0:
                if (lodVar.o && (view = lodVar.g) != null) {
                    view.setTranslationY(0.0f);
                    lodVar.d.setTranslationY(0.0f);
                }
                lodVar.d.setVisibility(8);
                lodVar.d.setTransitioning(false);
                lodVar.s = null;
                la7 la7Var = lodVar.k;
                if (la7Var != null) {
                    la7Var.u(lodVar.j);
                    lodVar.j = null;
                    lodVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = lodVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = b3d.a;
                    r2d.c(actionBarOverlayLayout);
                    return;
                }
                return;
            default:
                lodVar.s = null;
                lodVar.d.requestLayout();
                return;
        }
    }
}
