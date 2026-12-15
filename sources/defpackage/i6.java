package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class i6 implements vz7, vd, i45 {
    public final byte a;
    public final e b;

    public i6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final int h() {
        return this.b.getThemedColor(cyb.U6);
    }

    @Override
    public final void o(defpackage.de r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i6.o(de, int):void");
    }

    @Override
    public final ndd r1(View view, ndd nddVar) {
        return this.b.onInsetsInternal(view, nddVar);
    }
}
