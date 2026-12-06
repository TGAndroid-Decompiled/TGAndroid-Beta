package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class i6 implements by7, td, q25 {
    public final byte a;
    public final e b;

    public i6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final int i() {
        return this.b.getThemedColor(svb.a7);
    }

    @Override
    public final void r(defpackage.wd r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i6.r(wd, int):void");
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        byte b = this.a;
        return this.b.onInsetsInternal(view, zadVar);
    }
}
