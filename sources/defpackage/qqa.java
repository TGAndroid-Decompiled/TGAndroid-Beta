package defpackage;

import android.graphics.Point;
import org.telegram.ui.ActionBar.e;
public final class qqa implements tg9 {
    public final hqa a;
    public final nsa b;

    public qqa(nsa nsaVar, hqa hqaVar) {
        this.b = nsaVar;
        this.a = hqaVar;
    }

    @Override
    public final boolean mo5e(float r17, float r18, int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qqa.mo5e(float, float, int, android.view.View):boolean");
    }

    @Override
    public final void j() {
        e eVar = this.b.k1;
        if (eVar != null) {
            Point point = nm.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override
    public final void p(float f) {
        e eVar = this.b.k1;
        if (eVar != null) {
            Point point = nm.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
