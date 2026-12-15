package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class i6 implements yz7, vd, l45 {
    public final byte a;
    public final e b;

    public i6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final int h() {
        return this.b.getThemedColor(gyb.U6);
    }

    @Override
    public final void o(defpackage.de r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i6.o(de, int):void");
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        return this.b.onInsetsInternal(view, rddVar);
    }
}
