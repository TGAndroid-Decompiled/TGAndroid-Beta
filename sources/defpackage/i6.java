package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class i6 implements gz7, vd, v35 {
    public final byte a;
    public final e b;

    public i6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        byte b = this.a;
        return this.b.onInsetsInternal(view, sbdVar);
    }

    @Override
    public final int g() {
        return this.b.getThemedColor(nwb.a7);
    }

    @Override
    public final void m(defpackage.de r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i6.m(de, int):void");
    }
}
