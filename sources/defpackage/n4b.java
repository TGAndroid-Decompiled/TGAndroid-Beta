package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;
public final class n4b extends AnimatorListenerAdapter {
    public final p4b a;

    public n4b(p4b p4bVar) {
        this.a = p4bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        p4b p4bVar = this.a;
        afa afaVar = p4bVar.q0;
        p4bVar.A0 = p4bVar.z0;
        p4bVar.d(p4bVar.c0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = p4bVar.e;
        int i = 2 - p4bVar.z0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) p4bVar.e0.f;
        k9b.f1(p4bVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - p4bVar.z0].document, 160);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) p4bVar.f0.f;
        if (stargiftattributepattern != null) {
            qm l = qm.l(glc.t0, 7, stargiftattributepattern.document);
            l.m = true;
            l.u();
        }
        bm.r(afaVar);
        bm.g3(afaVar, 2500L);
    }
}
