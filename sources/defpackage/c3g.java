package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;
public final class c3g extends yjf {
    public final byte a;
    public final e3g b;

    public c3g(e3g e3gVar, byte b) {
        this.a = b;
        this.b = e3gVar;
    }

    @Override
    public final void c() {
        View view;
        byte b = this.a;
        e3g e3gVar = this.b;
        switch (b) {
            case 0:
                if (e3gVar.o && (view = e3gVar.g) != null) {
                    view.setTranslationY(0.0f);
                    e3gVar.d.setTranslationY(0.0f);
                }
                e3gVar.d.setVisibility(8);
                e3gVar.d.setTransitioning(false);
                e3gVar.s = null;
                c57 c57Var = e3gVar.k;
                if (c57Var != null) {
                    c57Var.y(e3gVar.j);
                    e3gVar.j = null;
                    e3gVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = e3gVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = cif.a;
                    shf.c(actionBarOverlayLayout);
                    return;
                }
                return;
            default:
                e3gVar.s = null;
                e3gVar.d.requestLayout();
                return;
        }
    }
}
