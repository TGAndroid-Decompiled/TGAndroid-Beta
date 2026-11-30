package defpackage;

import android.graphics.Point;
import org.telegram.ui.ActionBar.e;
public final class fja implements c99 {
    public final uia a;
    public final sla b;

    public fja(sla slaVar, uia uiaVar) {
        this.b = slaVar;
        this.a = uiaVar;
    }

    @Override
    public final boolean mo8d(float r17, float r18, int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fja.mo8d(float, float, int, android.view.View):boolean");
    }

    @Override
    public final void f() {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = gl.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override
    public final void h(float f) {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = gl.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
