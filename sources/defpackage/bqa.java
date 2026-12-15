package defpackage;

import android.graphics.Point;
import org.telegram.ui.ActionBar.e;
public final class bqa implements uf9 {
    public final qpa a;
    public final qsa b;

    public bqa(qsa qsaVar, qpa qpaVar) {
        this.b = qsaVar;
        this.a = qpaVar;
    }

    @Override
    public final void e() {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = bm.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override
    public final boolean mo4g(float r17, float r18, int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bqa.mo4g(float, float, int, android.view.View):boolean");
    }

    @Override
    public final void h(float f) {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = bm.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
