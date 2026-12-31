package defpackage;

import android.view.View;
public final class a0a implements View.OnClickListener {
    public final xc a;

    public a0a(xc xcVar) {
        this.a = xcVar;
    }

    @Override
    public final void onClick(View view) {
        b0a b0aVar = (b0a) this.a.d;
        for (int i = 0; i < b0aVar.e.size(); i++) {
            z77 z77Var = (z77) b0aVar.e.get(i);
            boolean z = b0aVar.L;
            int i2 = zhf.w0;
            if (z) {
                le4.I(l5.a(i2).a).g(z77Var.I0());
            } else {
                le4.I(l5.a(i2).a).a0(z77Var.I0(), z77Var, 0, 0);
                ls3.q(b0aVar.d).y();
            }
        }
        b0aVar.d(true);
    }
}
