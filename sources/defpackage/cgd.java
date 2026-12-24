package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;
public final class cgd extends wwc {
    public final byte a;
    public final fgd b;

    public cgd(fgd fgdVar, byte b) {
        this.a = b;
        this.b = fgdVar;
    }

    @Override
    public final void c() {
        View view;
        byte b = this.a;
        fgd fgdVar = this.b;
        switch (b) {
            case 0:
                if (fgdVar.o && (view = fgdVar.g) != null) {
                    view.setTranslationY(0.0f);
                    fgdVar.d.setTranslationY(0.0f);
                }
                fgdVar.d.setVisibility(8);
                fgdVar.d.setTransitioning(false);
                fgdVar.s = null;
                vj2 vj2Var = fgdVar.k;
                if (vj2Var != null) {
                    vj2Var.P(fgdVar.j);
                    fgdVar.j = null;
                    fgdVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = fgdVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = cvc.a;
                    suc.c(actionBarOverlayLayout);
                    return;
                }
                return;
            default:
                fgdVar.s = null;
                fgdVar.d.requestLayout();
                return;
        }
    }
}
