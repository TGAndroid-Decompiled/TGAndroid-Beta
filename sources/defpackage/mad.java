package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;
public final class mad extends krc {
    public final byte a;
    public final oad b;

    public mad(oad oadVar, byte b) {
        this.a = b;
        this.b = oadVar;
    }

    @Override
    public final void c() {
        View view;
        byte b = this.a;
        oad oadVar = this.b;
        switch (b) {
            case 0:
                if (oadVar.o && (view = oadVar.g) != null) {
                    view.setTranslationY(0.0f);
                    oadVar.d.setTranslationY(0.0f);
                }
                oadVar.d.setVisibility(8);
                oadVar.d.setTransitioning(false);
                oadVar.s = null;
                jj2 jj2Var = oadVar.k;
                if (jj2Var != null) {
                    jj2Var.C(oadVar.j);
                    oadVar.j = null;
                    oadVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = oadVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = qpc.a;
                    gpc.c(actionBarOverlayLayout);
                    return;
                }
                return;
            default:
                oadVar.s = null;
                oadVar.d.requestLayout();
                return;
        }
    }
}
