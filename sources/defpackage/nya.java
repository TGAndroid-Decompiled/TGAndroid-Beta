package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;
public final class nya extends AnimatorListenerAdapter {
    public final oya a;

    public nya(oya oyaVar) {
        this.a = oyaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        oya oyaVar = this.a;
        lqa lqaVar = oyaVar.p0;
        oyaVar.z0 = oyaVar.y0;
        oyaVar.d(oyaVar.b0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = oyaVar.e;
        int i = 2 - oyaVar.y0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) oyaVar.d0.f;
        h3b.d1(oyaVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - oyaVar.y0].document, 160);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) oyaVar.e0.f;
        if (stargiftattributepattern != null) {
            wl l = wl.l(wec.t0, 7, stargiftattributepattern.document);
            l.m = true;
            l.u();
        }
        hl.r(lqaVar);
        hl.e3(lqaVar, 2500L);
    }
}
