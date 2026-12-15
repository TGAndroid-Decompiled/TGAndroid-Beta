package defpackage;

import android.content.Context;
public final class lsa extends ksa {
    public final msa H;

    public lsa(msa msaVar, Context context, int i) {
        super(msaVar.e, context, i, false);
        this.H = msaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        msa msaVar = this.H;
        nsa nsaVar = msaVar.e;
        int i = msaVar.a;
        int[] iArr = nsa.y2;
        gra R = nsaVar.R(i);
        if (R != null && R.n.getVisibility() == 0) {
            msaVar.d.f();
        }
        if (R != null) {
            cqa cqaVar = R.w;
            rfb rfbVar = this.s;
            if (rfbVar != null && (rfbVar.k() || (nsaVar.f0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            cqaVar.e(z, true);
        }
    }
}
