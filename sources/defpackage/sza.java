package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;
public final class sza extends AnimatorListenerAdapter {
    public final tza a;

    public sza(tza tzaVar) {
        this.a = tzaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        tza tzaVar = this.a;
        ona onaVar = tzaVar.p0;
        tzaVar.z0 = tzaVar.y0;
        tzaVar.d(tzaVar.b0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = tzaVar.e;
        int i = 2 - tzaVar.y0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) tzaVar.d0.f;
        m4b.e1(tzaVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - tzaVar.y0].document, 160);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) tzaVar.e0.f;
        if (stargiftattributepattern != null) {
            vl l = vl.l(dgc.t0, 7, stargiftattributepattern.document);
            l.m = true;
            l.u();
        }
        gl.r(onaVar);
        gl.e3(onaVar, 2500L);
    }
}
