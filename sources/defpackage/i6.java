package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class i6 implements a78, we, fa5 {
    public final byte a;
    public final e b;

    public i6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final int i() {
        e eVar = this.b;
        return eVar.getThemedColor(eVar.getSimpleGlassBackgroundColorKey());
    }

    @Override
    public final void y(defpackage.ef r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i6.y(ef, int):void");
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        return this.b.onInsetsInternal(view, ipdVar);
    }
}
