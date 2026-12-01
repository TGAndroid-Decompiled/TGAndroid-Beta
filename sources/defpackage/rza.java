package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;
public final class rza extends AnimatorListenerAdapter {
    public final sza a;

    public rza(sza szaVar) {
        this.a = szaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        sza szaVar = this.a;
        hoa hoaVar = szaVar.p0;
        szaVar.z0 = szaVar.y0;
        szaVar.d(szaVar.b0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = szaVar.e;
        int i = 2 - szaVar.y0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) szaVar.d0.f;
        l4b.d1(szaVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - szaVar.y0].document, 160);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) szaVar.e0.f;
        if (stargiftattributepattern != null) {
            vl l = vl.l(bgc.t0, 7, stargiftattributepattern.document);
            l.m = true;
            l.u();
        }
        gl.r(hoaVar);
        gl.e3(hoaVar, 2500L);
    }
}
