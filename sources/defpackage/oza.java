package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;
public final class oza extends AnimatorListenerAdapter {
    public final pza a;

    public oza(pza pzaVar) {
        this.a = pzaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        pza pzaVar = this.a;
        lna lnaVar = pzaVar.p0;
        pzaVar.z0 = pzaVar.y0;
        pzaVar.d(pzaVar.b0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = pzaVar.e;
        int i = 2 - pzaVar.y0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) pzaVar.d0.f;
        i4b.d1(pzaVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - pzaVar.y0].document, 160);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) pzaVar.e0.f;
        if (stargiftattributepattern != null) {
            vl l = vl.l(yfc.t0, 7, stargiftattributepattern.document);
            l.m = true;
            l.u();
        }
        gl.r(lnaVar);
        gl.e3(lnaVar, 2500L);
    }
}
