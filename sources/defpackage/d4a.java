package defpackage;

import android.view.View;
public final class d4a implements View.OnClickListener {
    public final vc a;

    public d4a(vc vcVar) {
        this.a = vcVar;
    }

    @Override
    public final void onClick(View view) {
        e4a e4aVar = (e4a) this.a.d;
        for (int i = 0; i < e4aVar.e.size(); i++) {
            xa7 xa7Var = (xa7) e4aVar.e.get(i);
            boolean z = e4aVar.L;
            int i2 = b6f.w0;
            if (z) {
                og4.I(j5.a(i2).a).g(xa7Var.I0());
            } else {
                og4.I(j5.a(i2).a).a0(xa7Var.I0(), xa7Var, 0, 0);
                au3.q(e4aVar.d).y();
            }
        }
        e4aVar.d(true);
    }
}
