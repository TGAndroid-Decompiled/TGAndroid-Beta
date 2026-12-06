package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;
public final class h2b extends AnimatorListenerAdapter {
    public final i2b a;

    public h2b(i2b i2bVar) {
        this.a = i2bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        i2b i2bVar = this.a;
        kna knaVar = i2bVar.p0;
        i2bVar.z0 = i2bVar.y0;
        i2bVar.d(i2bVar.b0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = i2bVar.e;
        int i = 2 - i2bVar.y0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) i2bVar.d0.f;
        c7b.e1(i2bVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - i2bVar.y0].document, 160);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) i2bVar.e0.f;
        if (stargiftattributepattern != null) {
            jm l = jm.l(uic.t0, 7, stargiftattributepattern.document);
            l.m = true;
            l.u();
        }
        ul.r(knaVar);
        ul.f3(knaVar, 2500L);
    }
}
