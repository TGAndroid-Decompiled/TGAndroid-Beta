package defpackage;

import android.content.Context;
public final class hpa extends sqa {
    public final byte K;
    public final Object L;

    public hpa(uqa uqaVar, Context context, byte b) {
        super(uqaVar, context, 0, false);
        this.K = b;
        switch (b) {
            case 1:
                this.L = uqaVar;
                super(uqaVar, context, 0, true);
                return;
            default:
                this.L = uqaVar;
                return;
        }
    }

    @Override
    public final void f() {
        byte b = this.K;
        boolean z = false;
        Object obj = this.L;
        switch (b) {
            case 0:
                super.f();
                uqa uqaVar = (uqa) obj;
                spa R = uqaVar.R(8);
                if (R != null) {
                    o42 o42Var = R.r;
                    wdb wdbVar = this.s;
                    if (wdbVar != null && (wdbVar.k() || (uqaVar.g0() && this.s.g() > 0))) {
                        z = true;
                    }
                    o42Var.e(z, true);
                    return;
                }
                return;
            case 1:
                super.f();
                uqa uqaVar2 = (uqa) obj;
                spa R2 = uqaVar2.R(9);
                if (R2 != null) {
                    o42 o42Var2 = R2.r;
                    wdb wdbVar2 = this.s;
                    if (wdbVar2 != null && (wdbVar2.k() || (uqaVar2.g0() && this.s.g() > 0))) {
                        z = true;
                    }
                    o42Var2.e(z, true);
                    return;
                }
                return;
            default:
                super.f();
                tqa tqaVar = (tqa) obj;
                uqa uqaVar3 = tqaVar.d;
                int i = tqaVar.a;
                int[] iArr = uqa.i2;
                spa R3 = uqaVar3.R(i);
                if (R3 != null) {
                    o42 o42Var3 = R3.r;
                    wdb wdbVar3 = this.s;
                    if (wdbVar3 != null && (wdbVar3.k() || (uqaVar3.g0() && this.s.g() > 0))) {
                        z = true;
                    }
                    o42Var3.e(z, true);
                    return;
                }
                return;
        }
    }

    public hpa(tqa tqaVar, Context context, int i) {
        super(tqaVar.d, context, i, false);
        this.K = (byte) 2;
        this.L = tqaVar;
    }
}
