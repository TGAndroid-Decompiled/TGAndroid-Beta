package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class h6 implements qu7, fd, k05 {
    public final byte a;
    public final e b;

    public h6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        byte b = this.a;
        return this.b.onInsetsInternal(view, a7dVar);
    }

    @Override
    public final int g() {
        return this.b.getThemedColor(xrb.a7);
    }

    @Override
    public final void u(defpackage.id r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6.u(id, int):void");
    }
}
