package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;
public final class p4b extends AnimatorListenerAdapter {
    public final r4b a;

    public p4b(r4b r4bVar) {
        this.a = r4bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        r4b r4bVar = this.a;
        bfa bfaVar = r4bVar.q0;
        r4bVar.A0 = r4bVar.z0;
        r4bVar.d(r4bVar.c0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = r4bVar.e;
        int i = 2 - r4bVar.z0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) r4bVar.e0.f;
        m9b.f1(r4bVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - r4bVar.z0].document, 160);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) r4bVar.f0.f;
        if (stargiftattributepattern != null) {
            qm l = qm.l(ilc.t0, 7, stargiftattributepattern.document);
            l.m = true;
            l.u();
        }
        bm.r(bfaVar);
        bm.g3(bfaVar, 2500L);
    }
}
