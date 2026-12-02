package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;
public final class l0b extends AnimatorListenerAdapter {
    public final m0b a;

    public l0b(m0b m0bVar) {
        this.a = m0bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        m0b m0bVar = this.a;
        foa foaVar = m0bVar.p0;
        m0bVar.z0 = m0bVar.y0;
        m0bVar.d(m0bVar.b0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = m0bVar.e;
        int i = 2 - m0bVar.y0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) m0bVar.d0.f;
        f5b.e1(m0bVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - m0bVar.y0].document, 160);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) m0bVar.e0.f;
        if (stargiftattributepattern != null) {
            dm l = dm.l(ygc.t0, 7, stargiftattributepattern.document);
            l.m = true;
            l.u();
        }
        ol.r(foaVar);
        ol.e3(foaVar, 2500L);
    }
}
