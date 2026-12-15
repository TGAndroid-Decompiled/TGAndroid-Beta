package defpackage;

import android.graphics.Point;
import org.telegram.ui.ActionBar.e;
public final class cqa implements vf9 {
    public final rpa a;
    public final rsa b;

    public cqa(rsa rsaVar, rpa rpaVar) {
        this.b = rsaVar;
        this.a = rpaVar;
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
    public final boolean mo5g(float r17, float r18, int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cqa.mo5g(float, float, int, android.view.View):boolean");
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
