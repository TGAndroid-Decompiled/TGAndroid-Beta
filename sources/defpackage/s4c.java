package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class s4c implements q02, mg7, lw7, dc9 {
    public final r5c a;

    public s4c(r5c r5cVar) {
        this.a = r5cVar;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.K0(tL_error);
    }

    @Override
    public final void e(boolean z, boolean z2) {
        r5c r5cVar = this.a;
        r5cVar.V0.j(r5cVar.S0.b(), z, z2);
    }

    @Override
    public final boolean mo17h(float f, float f2, int i, View view) {
        return this.a.J0(view, f);
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        int i = d9dVar.a.f(519).d;
        r5c r5cVar = this.a;
        r5cVar.h1 = i;
        n5c n5cVar = r5cVar.s0;
        if (n5cVar != null) {
            n5cVar.setPadding(0, 0, 0, i);
        }
        u3c u3cVar = r5cVar.n;
        if (u3cVar != null) {
            ((TextView) u3cVar.d).setTranslationY((-r5cVar.h1) - r5cVar.g1);
        }
        r5cVar.h.setTranslationY(((-r5cVar.Y0) - r5cVar.h1) - r5cVar.g1);
        r5cVar.C0();
        return d9d.b;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void l(float f) {
    }
}
