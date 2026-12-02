package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class h6 implements lw7, md, b25 {
    public final byte a;
    public final e b;

    public h6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final int g() {
        return this.b.getThemedColor(xtb.a7);
    }

    @Override
    public final void n(defpackage.pd r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6.n(pd, int):void");
    }

    @Override
    public final e9d p0(View view, e9d e9dVar) {
        byte b = this.a;
        return this.b.onInsetsInternal(view, e9dVar);
    }
}
