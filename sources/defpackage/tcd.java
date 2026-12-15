package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;
public final class tcd extends ptc {
    public final byte a;
    public final vcd b;

    public tcd(vcd vcdVar, byte b) {
        this.a = b;
        this.b = vcdVar;
    }

    @Override
    public final void c() {
        View view;
        byte b = this.a;
        vcd vcdVar = this.b;
        switch (b) {
            case 0:
                if (vcdVar.o && (view = vcdVar.g) != null) {
                    view.setTranslationY(0.0f);
                    vcdVar.d.setTranslationY(0.0f);
                }
                vcdVar.d.setVisibility(8);
                vcdVar.d.setTransitioning(false);
                vcdVar.s = null;
                vj2 vj2Var = vcdVar.k;
                if (vj2Var != null) {
                    vj2Var.A(vcdVar.j);
                    vcdVar.j = null;
                    vcdVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = vcdVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = vrc.a;
                    lrc.c(actionBarOverlayLayout);
                    return;
                }
                return;
            default:
                vcdVar.s = null;
                vcdVar.d.requestLayout();
                return;
        }
    }
}
