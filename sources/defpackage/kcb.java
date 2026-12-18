package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;
public final class kcb extends AnimatorListenerAdapter {
    public final lcb a;

    public kcb(lcb lcbVar) {
        this.a = lcbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        lcb lcbVar = this.a;
        ibb ibbVar = lcbVar.t0;
        lcbVar.D0 = lcbVar.C0;
        lcbVar.d(lcbVar.f0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = lcbVar.e;
        int i = 2 - lcbVar.C0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) lcbVar.h0.f;
        fhb.m1(lcbVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - lcbVar.C0].document, 160);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) lcbVar.i0.f;
        if (stargiftattributepattern != null) {
            rm l = rm.l(ztc.w0, 7, stargiftattributepattern.document);
            l.m = true;
            l.t();
        }
        cm.r(ibbVar);
        cm.g3(ibbVar, 2500L);
    }
}
