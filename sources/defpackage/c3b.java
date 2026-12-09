package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;
public final class c3b extends AnimatorListenerAdapter {
    public final d3b a;

    public c3b(d3b d3bVar) {
        this.a = d3bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        d3b d3bVar = this.a;
        jea jeaVar = d3bVar.q0;
        d3bVar.A0 = d3bVar.z0;
        d3bVar.d(d3bVar.c0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = d3bVar.e;
        int i = 2 - d3bVar.z0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) d3bVar.e0.f;
        y7b.e1(d3bVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - d3bVar.z0].document, 160);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) d3bVar.f0.f;
        if (stargiftattributepattern != null) {
            qm l = qm.l(njc.t0, 7, stargiftattributepattern.document);
            l.m = true;
            l.u();
        }
        bm.r(jeaVar);
        bm.g3(jeaVar, 2500L);
    }
}
