package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;
public final class beb extends AnimatorListenerAdapter {
    public final ceb a;

    public beb(ceb cebVar) {
        this.a = cebVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ceb cebVar = this.a;
        tcb tcbVar = cebVar.t0;
        cebVar.D0 = cebVar.C0;
        cebVar.d(cebVar.f0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = cebVar.e;
        int i = 2 - cebVar.C0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) cebVar.h0.f;
        wib.m1(cebVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - cebVar.C0].document, 160);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) cebVar.i0.f;
        if (stargiftattributepattern != null) {
            pn l = pn.l(mfe.w0, 7, stargiftattributepattern.document);
            l.m = true;
            l.t();
        }
        an.r(tcbVar);
        an.i3(tcbVar, 2500L);
    }
}
