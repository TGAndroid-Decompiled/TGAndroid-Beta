package defpackage;

import android.graphics.Point;
import org.telegram.ui.ActionBar.e;
public final class boa implements td9 {
    public final qna a;
    public final oqa b;

    public boa(oqa oqaVar, qna qnaVar) {
        this.b = oqaVar;
        this.a = qnaVar;
    }

    @Override
    public final boolean mo5c(float r17, float r18, int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.boa.mo5c(float, float, int, android.view.View):boolean");
    }

    @Override
    public final void j() {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = ul.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override
    public final void o(float f) {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = ul.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
