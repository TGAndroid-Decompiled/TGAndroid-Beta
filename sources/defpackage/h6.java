package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class h6 implements it7, ed, pz4 {
    public final byte a;
    public final e b;

    public h6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        byte b = this.a;
        return this.b.onInsetsInternal(view, i5dVar);
    }

    @Override
    public final int h() {
        return this.b.getThemedColor(pqb.a7);
    }

    @Override
    public final void w(defpackage.hd r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6.w(hd, int):void");
    }
}
