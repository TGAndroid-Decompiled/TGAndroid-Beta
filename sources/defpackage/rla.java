package defpackage;

import android.graphics.Point;
import org.telegram.ui.ActionBar.e;
public final class rla implements lb9 {
    public final gla a;
    public final foa b;

    public rla(foa foaVar, gla glaVar) {
        this.b = foaVar;
        this.a = glaVar;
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
    public final boolean mo23h(float r17, float r18, int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rla.mo23h(float, float, int, android.view.View):boolean");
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
