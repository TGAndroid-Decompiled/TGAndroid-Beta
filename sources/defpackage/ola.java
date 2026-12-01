package defpackage;

import android.graphics.Point;
import org.telegram.ui.ActionBar.e;
public final class ola implements hb9 {
    public final dla a;
    public final coa b;

    public ola(coa coaVar, dla dlaVar) {
        this.b = coaVar;
        this.a = dlaVar;
    }

    @Override
    public final void g() {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = gl.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override
    public final boolean mo21h(float r17, float r18, int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ola.mo21h(float, float, int, android.view.View):boolean");
    }

    @Override
    public final void l(float f) {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = gl.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
