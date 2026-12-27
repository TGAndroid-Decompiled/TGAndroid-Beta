package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class gia implements fo9 {
    public final int a;
    public final Context b;
    public final krd c;
    public final Integer d;
    public final pja e;

    public gia(pja pjaVar, int i, Context context, krd krdVar, Integer num) {
        this.e = pjaVar;
        this.a = i;
        this.b = context;
        this.c = krdVar;
        this.d = num;
    }

    @Override
    public final boolean mo9d(float f, float f2, int i, View view) {
        pja pjaVar = this.e;
        int i2 = pjaVar.c0;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && pjaVar.l1 && (view instanceof zia)) {
            if (i3 != 1 && i3 != 8) {
                zia ziaVar = (zia) view;
                if (ziaVar.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = ziaVar.s;
                    fia fiaVar = new fia(this, this.b, pjaVar.Y1, pjaVar, ziaVar, this.c, view, tL_starGiftUnique);
                    pjaVar.b1 = fiaVar;
                    fiaVar.show();
                    try {
                        view.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    return true;
                }
            } else {
                pjaVar.j();
                try {
                    pjaVar.performHapticFeedback(0);
                } catch (Exception unused2) {
                }
                zia ziaVar2 = (zia) view;
                if (!ziaVar2.r && !mfe.h(i2).p()) {
                    ao aoVar = ziaVar2.e;
                    TLRPC.Document document = aoVar.document;
                    if (document == null) {
                        document = pn.e(i2, aoVar.documentId);
                    }
                    pjaVar.n(ziaVar2, Long.valueOf(ziaVar2.e.documentId), document, ziaVar2.s, null);
                    return true;
                }
                pjaVar.W0 = ziaVar2;
                pjaVar.Y0 = 0.0f;
                pjaVar.X0 = false;
                if (ziaVar2.r) {
                    pja.c(pjaVar, null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) q57.e0(i2).r.get(pjaVar.W0.x.f);
                    if (tL_availableReaction != null) {
                        pjaVar.Z0.Y(oz5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", pjaVar.W0.x, 0);
                    }
                } else {
                    pja.c(pjaVar, new pn(4, i2, pjaVar.W0.e.documentId));
                }
                pjaVar.l0.invalidate();
                pjaVar.k();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void g() {
        pja pjaVar = this.e;
        if (pjaVar.W0 != null) {
            pjaVar.X0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(pjaVar.Y0, 0.0f);
            ofFloat.addUpdateListener(new fga(this, (byte) 1));
            ofFloat.addListener(new e59(this, (byte) 18));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(d93.f);
            ofFloat.start();
        }
    }

    @Override
    public final void j(float f) {
    }
}
