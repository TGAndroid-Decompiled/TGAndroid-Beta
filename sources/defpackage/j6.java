package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class j6 implements lx7, te, g35 {
    public final byte a;
    public final e b;

    public j6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        return this.b.onInsetsInternal(view, qbgVar);
    }

    @Override
    public final int h() {
        e eVar = this.b;
        return eVar.getThemedColor(eVar.getSimpleGlassBackgroundColorKey());
    }

    @Override
    public final void q(defpackage.bf r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j6.q(bf, int):void");
    }
}
