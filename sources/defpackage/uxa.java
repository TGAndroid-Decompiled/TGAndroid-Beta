package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class uxa extends AnimatorListenerAdapter {
    public final vxa a;

    public uxa(vxa vxaVar) {
        this.a = vxaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        vxa vxaVar = this.a;
        jva jvaVar = vxaVar.t0;
        vxaVar.D0 = vxaVar.C0;
        vxaVar.d(vxaVar.f0);
        vwc[] vwcVarArr = vxaVar.e;
        int i = 2 - vxaVar.C0;
        vwcVarArr[i] = (vwc) vxaVar.h0.f;
        n2b.n1(vxaVar.d[i].getImageReceiver(), vwcVarArr[2 - vxaVar.C0].document, 160);
        zwc zwcVar = (zwc) vxaVar.i0.f;
        if (zwcVar != null) {
            en l = en.l(zhf.w0, 7, zwcVar.document);
            l.m = true;
            l.t();
        }
        pm.r(jvaVar);
        pm.i3(jvaVar, 2500L);
    }
}
