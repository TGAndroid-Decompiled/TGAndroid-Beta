package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class t0d implements View.OnAttachStateChangeListener {
    public final om5 a;
    public final TL_wallet.walletTransaction[] b;
    public final s0d c;
    public final int d;
    public final vmc e;
    public final as7[] f;
    public final String[] h;
    public final boolean[] n;

    public t0d(om5 om5Var, TL_wallet.walletTransaction[] wallettransactionArr, s0d s0dVar, int i, vmc vmcVar, as7[] as7VarArr, String[] strArr, boolean[] zArr) {
        this.a = om5Var;
        this.b = wallettransactionArr;
        this.c = s0dVar;
        this.d = i;
        this.e = vmcVar;
        this.f = as7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        s0d s0dVar = this.c;
        if (s0dVar != null) {
            int i = this.d;
            uv7.f(i).b(s0dVar, uv7.e4);
            uv7.f(i).b(s0dVar, uv7.f4);
        }
        vmc vmcVar = this.e;
        if (vmcVar != null) {
            this.f[0].n(new f0d(vmcVar, this.h, this.n, (byte) 2));
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        s0d s0dVar = this.c;
        if (s0dVar != null) {
            int i = this.d;
            uv7.f(i).n(s0dVar, uv7.e4);
            uv7.f(i).n(s0dVar, uv7.f4);
        }
    }
}
