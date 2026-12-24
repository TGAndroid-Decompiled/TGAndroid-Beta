package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;
public final class j6b extends AnimatorListenerAdapter {
    public final k6b a;

    public j6b(k6b k6bVar) {
        this.a = k6bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        k6b k6bVar = this.a;
        jha jhaVar = k6bVar.q0;
        k6bVar.A0 = k6bVar.z0;
        k6bVar.d(k6bVar.c0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = k6bVar.e;
        int i = 2 - k6bVar.z0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) k6bVar.e0.f;
        fbb.f1(k6bVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - k6bVar.z0].document, 160);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) k6bVar.f0.f;
        if (stargiftattributepattern != null) {
            qm l = qm.l(znc.t0, 7, stargiftattributepattern.document);
            l.m = true;
            l.t();
        }
        bm.r(jhaVar);
        bm.h3(jhaVar, 2500L);
    }
}
