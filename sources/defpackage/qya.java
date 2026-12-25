package defpackage;

import android.graphics.Point;
import org.telegram.ui.ActionBar.e;
public final class qya implements ln9 {
    public final hya a;
    public final a1b b;

    public qya(a1b a1bVar, hya hyaVar) {
        this.b = a1bVar;
        this.a = hyaVar;
    }

    @Override
    public final void e() {
        e eVar = this.b.k1;
        if (eVar != null) {
            Point point = cn.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override
    public final boolean mo10f(float r17, float r18, int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qya.mo10f(float, float, int, android.view.View):boolean");
    }

    @Override
    public final void j(float f) {
        e eVar = this.b.k1;
        if (eVar != null) {
            Point point = cn.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
