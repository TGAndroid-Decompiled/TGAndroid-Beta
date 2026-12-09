package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;
public final class uad extends urc {
    public final byte a;
    public final wad b;

    public uad(wad wadVar, byte b) {
        this.a = b;
        this.b = wadVar;
    }

    @Override
    public final void c() {
        View view;
        byte b = this.a;
        wad wadVar = this.b;
        switch (b) {
            case 0:
                if (wadVar.o && (view = wadVar.g) != null) {
                    view.setTranslationY(0.0f);
                    wadVar.d.setTranslationY(0.0f);
                }
                wadVar.d.setVisibility(8);
                wadVar.d.setTransitioning(false);
                wadVar.s = null;
                jj2 jj2Var = wadVar.k;
                if (jj2Var != null) {
                    jj2Var.w(wadVar.j);
                    wadVar.j = null;
                    wadVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = wadVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = aqc.a;
                    qpc.c(actionBarOverlayLayout);
                    return;
                }
                return;
            default:
                wadVar.s = null;
                wadVar.d.requestLayout();
                return;
        }
    }
}
