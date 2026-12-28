package defpackage;

import android.content.Context;
import android.view.View;
public final class ksf extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        lsf lsfVar = (lsf) view;
        ssc sscVar = (ssc) d3fVar.H;
        lsfVar.getClass();
        psc pscVar = sscVar.manifest;
        if (pscVar != null) {
            f2d f2dVar = pscVar.icon;
            if (f2dVar != null) {
                lsfVar.b.q(yt5.p(zuf.c(f2dVar)), "28_28", null, sscVar.manifest);
            }
            lsfVar.c.setText(sscVar.manifest.name);
            lsfVar.d.setText(nm.L0(sscVar.manifest.url, false));
        }
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new lsf(context, wieVar);
    }
}
