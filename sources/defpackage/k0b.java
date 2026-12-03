package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;
public final class k0b extends AnimatorListenerAdapter {
    public final l0b a;

    public k0b(l0b l0bVar) {
        this.a = l0bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        l0b l0bVar = this.a;
        eoa eoaVar = l0bVar.p0;
        l0bVar.z0 = l0bVar.y0;
        l0bVar.d(l0bVar.b0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = l0bVar.e;
        int i = 2 - l0bVar.y0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) l0bVar.d0.f;
        e5b.e1(l0bVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - l0bVar.y0].document, 160);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) l0bVar.e0.f;
        if (stargiftattributepattern != null) {
            dm l = dm.l(xgc.t0, 7, stargiftattributepattern.document);
            l.m = true;
            l.u();
        }
        ol.r(eoaVar);
        ol.e3(eoaVar, 2500L);
    }
}
