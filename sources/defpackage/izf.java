package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;
public final class izf extends bgf {
    public final byte a;
    public final kzf b;

    public izf(kzf kzfVar, byte b) {
        this.a = b;
        this.b = kzfVar;
    }

    @Override
    public final void c() {
        View view;
        byte b = this.a;
        kzf kzfVar = this.b;
        switch (b) {
            case 0:
                if (kzfVar.o && (view = kzfVar.g) != null) {
                    view.setTranslationY(0.0f);
                    kzfVar.d.setTranslationY(0.0f);
                }
                kzfVar.d.setVisibility(8);
                kzfVar.d.setTransitioning(false);
                kzfVar.s = null;
                v37 v37Var = kzfVar.k;
                if (v37Var != null) {
                    v37Var.y(kzfVar.j);
                    kzfVar.j = null;
                    kzfVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = kzfVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = fef.a;
                    vdf.c(actionBarOverlayLayout);
                    return;
                }
                return;
            default:
                kzfVar.s = null;
                kzfVar.d.requestLayout();
                return;
        }
    }
}
