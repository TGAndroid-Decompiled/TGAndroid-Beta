package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class u3c implements c02, rf7, rv7, hb9 {
    public final t4c a;

    public u3c(t4c t4cVar) {
        this.a = t4cVar;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.J0(tL_error);
    }

    @Override
    public final void e(boolean z, boolean z2) {
        t4c t4cVar = this.a;
        t4cVar.V0.j(t4cVar.S0.b(), z, z2);
    }

    @Override
    public final boolean mo21h(float f, float f2, int i, View view) {
        return this.a.I0(view, f);
    }

    @Override
    public final b8d q0(View view, b8d b8dVar) {
        int i = b8dVar.a.f(519).d;
        t4c t4cVar = this.a;
        t4cVar.h1 = i;
        p4c p4cVar = t4cVar.s0;
        if (p4cVar != null) {
            p4cVar.setPadding(0, 0, 0, i);
        }
        w2c w2cVar = t4cVar.n;
        if (w2cVar != null) {
            ((TextView) w2cVar.d).setTranslationY((-t4cVar.h1) - t4cVar.g1);
        }
        t4cVar.h.setTranslationY(((-t4cVar.Y0) - t4cVar.h1) - t4cVar.g1);
        t4cVar.B0();
        return b8d.b;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void l(float f) {
    }
}
