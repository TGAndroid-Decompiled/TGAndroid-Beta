package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class h6 implements st7, fe, l05 {
    public final byte a;
    public final e b;

    public h6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        byte b = this.a;
        return this.b.onInsetsInternal(view, t5dVar);
    }

    @Override
    public final int i() {
        return this.b.getThemedColor(brb.a7);
    }

    @Override
    public final void v(defpackage.ie r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6.v(ie, int):void");
    }
}
