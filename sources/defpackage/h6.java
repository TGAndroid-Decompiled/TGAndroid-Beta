package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class h6 implements t18, re, a65 {
    public final byte a;
    public final e b;

    public h6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final int k() {
        e eVar = this.b;
        return eVar.getThemedColor(eVar.getSimpleGlassBackgroundColorKey());
    }

    @Override
    public final void u(defpackage.ze r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6.u(ze, int):void");
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        return this.b.onInsetsInternal(view, b4gVar);
    }
}
