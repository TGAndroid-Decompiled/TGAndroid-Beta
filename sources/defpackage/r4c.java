package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class r4c implements p02, kg7, kw7, cc9 {
    public final q5c a;

    public r4c(q5c q5cVar) {
        this.a = q5cVar;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.K0(tL_error);
    }

    @Override
    public final void e(boolean z, boolean z2) {
        q5c q5cVar = this.a;
        q5cVar.V0.j(q5cVar.S0.b(), z, z2);
    }

    @Override
    public final boolean mo17h(float f, float f2, int i, View view) {
        return this.a.J0(view, f);
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        int i = d9dVar.a.f(519).d;
        q5c q5cVar = this.a;
        q5cVar.h1 = i;
        m5c m5cVar = q5cVar.s0;
        if (m5cVar != null) {
            m5cVar.setPadding(0, 0, 0, i);
        }
        t3c t3cVar = q5cVar.n;
        if (t3cVar != null) {
            ((TextView) t3cVar.d).setTranslationY((-q5cVar.h1) - q5cVar.g1);
        }
        q5cVar.h.setTranslationY(((-q5cVar.Y0) - q5cVar.h1) - q5cVar.g1);
        q5cVar.C0();
        return d9d.b;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void l(float f) {
    }
}
