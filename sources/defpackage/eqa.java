package defpackage;

import android.graphics.Point;
import org.telegram.ui.ActionBar.e;
public final class eqa implements xf9 {
    public final tpa a;
    public final tsa b;

    public eqa(tsa tsaVar, tpa tpaVar) {
        this.b = tsaVar;
        this.a = tpaVar;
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
    public final boolean mo0g(float r17, float r18, int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eqa.mo0g(float, float, int, android.view.View):boolean");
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
