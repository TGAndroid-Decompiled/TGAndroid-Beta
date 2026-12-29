package defpackage;

import android.content.Context;
public final class ara extends lsa {
    public final byte K;
    public final Object L;

    public ara(nsa nsaVar, Context context, byte b) {
        super(nsaVar, context, 0, false);
        this.K = b;
        switch (b) {
            case 1:
                this.L = nsaVar;
                super(nsaVar, context, 0, true);
                return;
            default:
                this.L = nsaVar;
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
                nsa nsaVar = (nsa) obj;
                lra R = nsaVar.R(8);
                if (R != null) {
                    p42 p42Var = R.r;
                    pfb pfbVar = this.s;
                    if (pfbVar != null && (pfbVar.k() || (nsaVar.g0() && this.s.g() > 0))) {
                        z = true;
                    }
                    p42Var.e(z, true);
                    return;
                }
                return;
            case 1:
                super.f();
                nsa nsaVar2 = (nsa) obj;
                lra R2 = nsaVar2.R(9);
                if (R2 != null) {
                    p42 p42Var2 = R2.r;
                    pfb pfbVar2 = this.s;
                    if (pfbVar2 != null && (pfbVar2.k() || (nsaVar2.g0() && this.s.g() > 0))) {
                        z = true;
                    }
                    p42Var2.e(z, true);
                    return;
                }
                return;
            default:
                super.f();
                msa msaVar = (msa) obj;
                nsa nsaVar3 = msaVar.d;
                int i = msaVar.a;
                int[] iArr = nsa.i2;
                lra R3 = nsaVar3.R(i);
                if (R3 != null) {
                    p42 p42Var3 = R3.r;
                    pfb pfbVar3 = this.s;
                    if (pfbVar3 != null && (pfbVar3.k() || (nsaVar3.g0() && this.s.g() > 0))) {
                        z = true;
                    }
                    p42Var3.e(z, true);
                    return;
                }
                return;
        }
    }

    public ara(msa msaVar, Context context, int i) {
        super(msaVar.d, context, i, false);
        this.K = (byte) 2;
        this.L = msaVar;
    }
}
