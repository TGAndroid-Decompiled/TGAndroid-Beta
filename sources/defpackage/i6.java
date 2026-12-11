package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class i6 implements ty7, ud, v35 {
    public final byte a;
    public final e b;

    public i6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        return this.b.onInsetsInternal(view, kbdVar);
    }

    @Override
    public final int f() {
        return this.b.getThemedColor(jwb.a7);
    }

    @Override
    public final void p(defpackage.ce r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i6.p(ce, int):void");
    }
}
