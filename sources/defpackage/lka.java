package defpackage;

import android.graphics.Point;
import org.telegram.ui.ActionBar.e;
public final class lka implements ia9 {
    public final aka a;
    public final yma b;

    public lka(yma ymaVar, aka akaVar) {
        this.b = ymaVar;
        this.a = akaVar;
    }

    @Override
    public final void g() {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = hl.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override
    public final boolean mo20h(float r17, float r18, int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lka.mo20h(float, float, int, android.view.View):boolean");
    }

    @Override
    public final void i(float f) {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = hl.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
