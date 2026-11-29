package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class u1c implements n02, ke7, st7, l99 {
    public final u2c a;

    public u1c(u2c u2cVar) {
        this.a = u2cVar;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        int i = t5dVar.a.f(519).d;
        u2c u2cVar = this.a;
        u2cVar.h1 = i;
        q2c q2cVar = u2cVar.s0;
        if (q2cVar != null) {
            q2cVar.setPadding(0, 0, 0, i);
        }
        w0c w0cVar = u2cVar.n;
        if (w0cVar != null) {
            ((TextView) w0cVar.d).setTranslationY((-u2cVar.h1) - u2cVar.g1);
        }
        u2cVar.h.setTranslationY(((-u2cVar.Y0) - u2cVar.h1) - u2cVar.g1);
        u2cVar.C0();
        return t5d.b;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.K0(tL_error);
    }

    @Override
    public final void e(boolean z, boolean z2) {
        u2c u2cVar = this.a;
        u2cVar.V0.j(u2cVar.S0.b(), z, z2);
    }

    @Override
    public final boolean mo22h(float f, float f2, int i, View view) {
        return this.a.J0(view, f);
    }

    @Override
    public final void g() {
    }

    @Override
    public final void i(float f) {
    }
}
