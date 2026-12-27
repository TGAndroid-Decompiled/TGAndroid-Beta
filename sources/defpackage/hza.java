package defpackage;

import android.graphics.Point;
import org.telegram.ui.ActionBar.e;
public final class hza implements fo9 {
    public final yya a;
    public final s1b b;

    public hza(s1b s1bVar, yya yyaVar) {
        this.b = s1bVar;
        this.a = yyaVar;
    }

    @Override
    public final boolean mo9d(float r17, float r18, int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hza.mo9d(float, float, int, android.view.View):boolean");
    }

    @Override
    public final void g() {
        e eVar = this.b.k1;
        if (eVar != null) {
            Point point = an.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override
    public final void j(float f) {
        e eVar = this.b.k1;
        if (eVar != null) {
            Point point = an.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
