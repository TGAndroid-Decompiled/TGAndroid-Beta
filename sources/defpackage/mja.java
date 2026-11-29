package defpackage;

import android.graphics.Point;
import org.telegram.ui.ActionBar.e;
public final class mja implements l99 {
    public final bja a;
    public final zla b;

    public mja(zla zlaVar, bja bjaVar) {
        this.b = zlaVar;
        this.a = bjaVar;
    }

    @Override
    public final void g() {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = hm.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override
    public final boolean mo22h(float r17, float r18, int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mja.mo22h(float, float, int, android.view.View):boolean");
    }

    @Override
    public final void i(float f) {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = hm.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
