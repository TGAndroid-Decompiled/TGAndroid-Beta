package defpackage;

import android.graphics.Point;
import org.telegram.ui.ActionBar.e;
public final class poa implements pe9 {
    public final eoa a;
    public final era b;

    public poa(era eraVar, eoa eoaVar) {
        this.b = eraVar;
        this.a = eoaVar;
    }

    @Override
    public final boolean mo14c(float r17, float r18, int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.poa.mo14c(float, float, int, android.view.View):boolean");
    }

    @Override
    public final void g() {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = am.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override
    public final void n(float f) {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = am.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
