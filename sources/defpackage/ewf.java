package defpackage;

import android.content.Context;
import android.view.View;
public final class ewf extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        fwf fwfVar = (fwf) view;
        lvc lvcVar = (lvc) v6fVar.H;
        fwfVar.getClass();
        ivc ivcVar = lvcVar.manifest;
        if (ivcVar != null) {
            z4d z4dVar = ivcVar.icon;
            if (z4dVar != null) {
                fwfVar.b.q(au5.p(wyf.c(z4dVar)), "28_28", null, lvcVar.manifest);
            }
            fwfVar.c.setText(lvcVar.manifest.name);
            fwfVar.d.setText(nm.L0(lvcVar.manifest.url, false));
        }
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new fwf(context, uleVar);
    }
}
