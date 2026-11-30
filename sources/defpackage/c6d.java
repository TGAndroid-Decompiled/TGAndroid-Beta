package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;
public final class c6d extends cnc {
    public final byte a;
    public final e6d b;

    public c6d(e6d e6dVar, byte b) {
        this.a = b;
        this.b = e6dVar;
    }

    @Override
    public final void c() {
        View view;
        byte b = this.a;
        e6d e6dVar = this.b;
        switch (b) {
            case 0:
                if (e6dVar.o && (view = e6dVar.g) != null) {
                    view.setTranslationY(0.0f);
                    e6dVar.d.setTranslationY(0.0f);
                }
                e6dVar.d.setVisibility(8);
                e6dVar.d.setTransitioning(false);
                e6dVar.s = null;
                uh2 uh2Var = e6dVar.k;
                if (uh2Var != null) {
                    uh2Var.M(e6dVar.j);
                    e6dVar.j = null;
                    e6dVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = e6dVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = hlc.a;
                    xkc.c(actionBarOverlayLayout);
                    return;
                }
                return;
            default:
                e6dVar.s = null;
                e6dVar.d.requestLayout();
                return;
        }
    }
}
