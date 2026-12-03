package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class h6 implements kw7, md, a25 {
    public final byte a;
    public final e b;

    public h6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final int g() {
        return this.b.getThemedColor(wtb.a7);
    }

    @Override
    public final void n(defpackage.pd r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6.n(pd, int):void");
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        byte b = this.a;
        return this.b.onInsetsInternal(view, d9dVar);
    }
}
