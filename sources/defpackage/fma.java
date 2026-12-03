package defpackage;

import android.graphics.Point;
import org.telegram.ui.ActionBar.e;
public final class fma implements cc9 {
    public final ula a;
    public final toa b;

    public fma(toa toaVar, ula ulaVar) {
        this.b = toaVar;
        this.a = ulaVar;
    }

    @Override
    public final void g() {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = ol.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override
    public final boolean mo17h(float r17, float r18, int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fma.mo17h(float, float, int, android.view.View):boolean");
    }

    @Override
    public final void l(float f) {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = ol.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
