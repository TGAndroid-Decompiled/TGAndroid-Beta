package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;
public final class gcd extends dtc {
    public final byte a;
    public final icd b;

    public gcd(icd icdVar, byte b) {
        this.a = b;
        this.b = icdVar;
    }

    @Override
    public final void c() {
        View view;
        byte b = this.a;
        icd icdVar = this.b;
        switch (b) {
            case 0:
                if (icdVar.o && (view = icdVar.g) != null) {
                    view.setTranslationY(0.0f);
                    icdVar.d.setTranslationY(0.0f);
                }
                icdVar.d.setVisibility(8);
                icdVar.d.setTransitioning(false);
                icdVar.s = null;
                vj2 vj2Var = icdVar.k;
                if (vj2Var != null) {
                    vj2Var.A(icdVar.j);
                    icdVar.j = null;
                    icdVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = icdVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = jrc.a;
                    zqc.c(actionBarOverlayLayout);
                    return;
                }
                return;
            default:
                icdVar.s = null;
                icdVar.d.requestLayout();
                return;
        }
    }
}
