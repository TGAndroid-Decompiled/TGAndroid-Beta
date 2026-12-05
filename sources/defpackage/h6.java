package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class h6 implements ux7, nd, k25 {
    public final byte a;
    public final e b;

    public h6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        byte b = this.a;
        return this.b.onInsetsInternal(view, tadVar);
    }

    @Override
    public final int g() {
        return this.b.getThemedColor(lvb.a7);
    }

    @Override
    public final void n(defpackage.qd r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6.n(qd, int):void");
    }
}
