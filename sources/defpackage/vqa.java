package defpackage;

import android.content.Context;
public final class vqa extends ksa {
    public final nsa H;

    public vqa(nsa nsaVar, Context context) {
        super(nsaVar, context, 0, false);
        this.H = nsaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        nsa nsaVar = this.H;
        gra R = nsaVar.R(8);
        if (R != null && R.n.getVisibility() == 0) {
            nsaVar.g0.f();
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
