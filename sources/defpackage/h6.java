package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class h6 implements rv7, ed, g15 {
    public final byte a;
    public final e b;

    public h6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final int g() {
        return this.b.getThemedColor(zsb.a7);
    }

    @Override
    public final b8d q0(View view, b8d b8dVar) {
        byte b = this.a;
        return this.b.onInsetsInternal(view, b8dVar);
    }

    @Override
    public final void r(defpackage.hd r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6.r(hd, int):void");
    }
}
