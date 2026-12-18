package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class i6 implements i68, wd, y85 {
    public final byte a;
    public final e b;

    public i6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        return this.b.onInsetsInternal(view, codVar);
    }

    @Override
    public final int h() {
        return this.b.getThemedColor(j6c.U6);
    }

    @Override
    public final void p(defpackage.ee r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i6.p(ee, int):void");
    }
}
