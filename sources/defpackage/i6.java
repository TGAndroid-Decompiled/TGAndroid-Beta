package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class i6 implements x78, we, ha5 {
    public final byte a;
    public final e b;

    public i6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        return this.b.onInsetsInternal(view, rqdVar);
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
}
