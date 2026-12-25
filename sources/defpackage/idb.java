package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;
public final class idb extends AnimatorListenerAdapter {
    public final jdb a;

    public idb(jdb jdbVar) {
        this.a = jdbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        jdb jdbVar = this.a;
        gab gabVar = jdbVar.t0;
        jdbVar.D0 = jdbVar.C0;
        jdbVar.d(jdbVar.f0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = jdbVar.e;
        int i = 2 - jdbVar.C0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) jdbVar.h0.f;
        eib.m1(jdbVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - jdbVar.C0].document, 160);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) jdbVar.i0.f;
        if (stargiftattributepattern != null) {
            rn l = rn.l(yuc.w0, 7, stargiftattributepattern.document);
            l.m = true;
            l.t();
        }
        cn.r(gabVar);
        cn.h3(gabVar, 2500L);
    }
}
