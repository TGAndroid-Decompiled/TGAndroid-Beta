package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class i6 implements s78, ve, ba5 {
    public final byte a;
    public final e b;

    public i6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        return this.b.onInsetsInternal(view, w9fVar);
    }

    @Override
    public final int c() {
        e eVar = this.b;
        return eVar.getThemedColor(eVar.getSimpleGlassBackgroundColorKey());
    }

    @Override
    public final void o(defpackage.df r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i6.o(df, int):void");
    }
}
