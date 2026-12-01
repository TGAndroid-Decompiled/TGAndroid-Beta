package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;
public final class d7d extends doc {
    public final byte a;
    public final f7d b;

    public d7d(f7d f7dVar, byte b) {
        this.a = b;
        this.b = f7dVar;
    }

    @Override
    public final void c() {
        View view;
        byte b = this.a;
        f7d f7dVar = this.b;
        switch (b) {
            case 0:
                if (f7dVar.o && (view = f7dVar.g) != null) {
                    view.setTranslationY(0.0f);
                    f7dVar.d.setTranslationY(0.0f);
                }
                f7dVar.d.setVisibility(8);
                f7dVar.d.setTransitioning(false);
                f7dVar.s = null;
                ni2 ni2Var = f7dVar.k;
                if (ni2Var != null) {
                    ni2Var.A(f7dVar.j);
                    f7dVar.j = null;
                    f7dVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = f7dVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = imc.a;
                    ylc.c(actionBarOverlayLayout);
                    return;
                }
                return;
            default:
                f7dVar.s = null;
                f7dVar.d.requestLayout();
                return;
        }
    }
}
