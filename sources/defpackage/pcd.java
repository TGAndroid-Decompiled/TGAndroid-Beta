package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;
public final class pcd extends ltc {
    public final byte a;
    public final rcd b;

    public pcd(rcd rcdVar, byte b) {
        this.a = b;
        this.b = rcdVar;
    }

    @Override
    public final void c() {
        View view;
        byte b = this.a;
        rcd rcdVar = this.b;
        switch (b) {
            case 0:
                if (rcdVar.o && (view = rcdVar.g) != null) {
                    view.setTranslationY(0.0f);
                    rcdVar.d.setTranslationY(0.0f);
                }
                rcdVar.d.setVisibility(8);
                rcdVar.d.setTransitioning(false);
                rcdVar.s = null;
                vj2 vj2Var = rcdVar.k;
                if (vj2Var != null) {
                    vj2Var.A(rcdVar.j);
                    rcdVar.j = null;
                    rcdVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = rcdVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = rrc.a;
                    hrc.c(actionBarOverlayLayout);
                    return;
                }
                return;
            default:
                rcdVar.s = null;
                rcdVar.d.requestLayout();
                return;
        }
    }
}
