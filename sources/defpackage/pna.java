package defpackage;

import android.graphics.Point;
import org.telegram.ui.ActionBar.e;
public final class pna implements kd9 {
    public final ena a;
    public final bqa b;

    public pna(bqa bqaVar, ena enaVar) {
        this.b = bqaVar;
        this.a = enaVar;
    }

    @Override
    public final boolean mo11f(float r17, float r18, int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pna.mo11f(float, float, int, android.view.View):boolean");
    }

    @Override
    public final void k() {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = pl.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override
    public final void l(float f) {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = pl.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
