package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;
public final class nxa extends AnimatorListenerAdapter {
    public final oxa a;

    public nxa(oxa oxaVar) {
        this.a = oxaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        oxa oxaVar = this.a;
        mma mmaVar = oxaVar.p0;
        oxaVar.z0 = oxaVar.y0;
        oxaVar.d(oxaVar.b0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = oxaVar.e;
        int i = 2 - oxaVar.y0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) oxaVar.d0.f;
        h2b.e1(oxaVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - oxaVar.y0].document, 160);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) oxaVar.e0.f;
        if (stargiftattributepattern != null) {
            wm l = wm.l(aec.t0, 7, stargiftattributepattern.document);
            l.m = true;
            l.u();
        }
        hm.r(mmaVar);
        hm.d3(mmaVar, 2500L);
    }
}
