package defpackage;

import android.content.Context;
public final class moa extends ypa {
    public final bqa H;

    public moa(bqa bqaVar, Context context) {
        super(bqaVar, context, 0, false);
        this.H = bqaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        bqa bqaVar = this.H;
        xoa R = bqaVar.R(8);
        if (R != null && R.n.getVisibility() == 0) {
            bqaVar.g0.f();
        }
        if (R != null) {
            tna tnaVar = R.w;
            fdb fdbVar = this.s;
            if (fdbVar != null && (fdbVar.k() || (bqaVar.f0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            tnaVar.e(z, true);
        }
    }
}
