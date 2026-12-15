package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class r0d implements View.OnAttachStateChangeListener {
    public final mm5 a;
    public final TL_wallet.walletTransaction[] b;
    public final q0d c;
    public final int d;
    public final smc e;
    public final yr7[] f;
    public final String[] h;
    public final boolean[] n;

    public r0d(mm5 mm5Var, TL_wallet.walletTransaction[] wallettransactionArr, q0d q0dVar, int i, smc smcVar, yr7[] yr7VarArr, String[] strArr, boolean[] zArr) {
        this.a = mm5Var;
        this.b = wallettransactionArr;
        this.c = q0dVar;
        this.d = i;
        this.e = smcVar;
        this.f = yr7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        q0d q0dVar = this.c;
        if (q0dVar != null) {
            int i = this.d;
            sv7.f(i).b(q0dVar, sv7.e4);
            sv7.f(i).b(q0dVar, sv7.f4);
        }
        smc smcVar = this.e;
        if (smcVar != null) {
            this.f[0].n(new d0d(smcVar, this.h, this.n, (byte) 2));
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        q0d q0dVar = this.c;
        if (q0dVar != null) {
            int i = this.d;
            sv7.f(i).n(q0dVar, sv7.e4);
            sv7.f(i).n(q0dVar, sv7.f4);
        }
    }
}
