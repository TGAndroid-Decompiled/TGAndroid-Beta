package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class cbd implements View.OnAttachStateChangeListener {
    public final gr5 a;
    public final TL_wallet.walletTransaction[] b;
    public final bbd c;
    public final int d;
    public final rvc e;
    public final dy7[] f;
    public final String[] h;
    public final boolean[] n;

    public cbd(gr5 gr5Var, TL_wallet.walletTransaction[] wallettransactionArr, bbd bbdVar, int i, rvc rvcVar, dy7[] dy7VarArr, String[] strArr, boolean[] zArr) {
        this.a = gr5Var;
        this.b = wallettransactionArr;
        this.c = bbdVar;
        this.d = i;
        this.e = rvcVar;
        this.f = dy7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        bbd bbdVar = this.c;
        if (bbdVar != null) {
            int i = this.d;
            v18.f(i).b(bbdVar, v18.e4);
            v18.f(i).b(bbdVar, v18.f4);
        }
        rvc rvcVar = this.e;
        if (rvcVar != null) {
            this.f[0].m(new i4d(rvcVar, this.h, this.n, (byte) 7));
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        bbd bbdVar = this.c;
        if (bbdVar != null) {
            int i = this.d;
            v18.f(i).n(bbdVar, v18.e4);
            v18.f(i).n(bbdVar, v18.f4);
        }
    }
}
