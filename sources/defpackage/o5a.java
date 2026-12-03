package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class o5a implements dc9 {
    public final int a;
    public final Context b;
    public final stb c;
    public final Integer d;
    public final y6a e;

    public o5a(y6a y6aVar, int i, Context context, stb stbVar, Integer num) {
        this.e = y6aVar;
        this.a = i;
        this.b = context;
        this.c = stbVar;
        this.d = num;
    }

    @Override
    public final void g() {
        y6a y6aVar = this.e;
        if (y6aVar.T0 != null) {
            y6aVar.U0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(y6aVar.V0, 0.0f);
            ofFloat.addUpdateListener(new p89(this, (byte) 21));
            ofFloat.addListener(new rb9(this, (byte) 8));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(k63.f);
            ofFloat.start();
        }
    }

    @Override
    public final boolean mo17h(float f, float f2, int i, View view) {
        y6a y6aVar = this.e;
        int i2 = y6aVar.W;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && y6aVar.i1 && (view instanceof h6a)) {
            if (i3 != 1 && i3 != 8) {
                h6a h6aVar = (h6a) view;
                if (h6aVar.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = h6aVar.w;
                    n5a n5aVar = new n5a(this, this.b, y6aVar.V1, y6aVar, h6aVar, this.c, view, tL_starGiftUnique);
                    y6aVar.Y0 = n5aVar;
                    n5aVar.show();
                    try {
                        view.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    return true;
                }
            } else {
                y6aVar.k();
                try {
                    y6aVar.performHapticFeedback(0);
                } catch (Exception unused2) {
                }
                h6a h6aVar2 = (h6a) view;
                if (!h6aVar2.s && !ygc.h(i2).p()) {
                    pm pmVar = h6aVar2.e;
                    TLRPC.Document document = pmVar.document;
                    if (document == null) {
                        document = em.e(i2, pmVar.documentId);
                    }
                    y6aVar.o(h6aVar2, Long.valueOf(h6aVar2.e.documentId), document, h6aVar2.w, null);
                    return true;
                }
                y6aVar.T0 = h6aVar2;
                y6aVar.V0 = 0.0f;
                y6aVar.U0 = false;
                if (h6aVar2.s) {
                    y6a.c(y6aVar, null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iw6.d0(i2).r.get(y6aVar.T0.y.f);
                    if (tL_availableReaction != null) {
                        y6aVar.W0.Z(er5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", y6aVar.T0.y, 0);
                    }
                } else {
                    y6a.c(y6aVar, new em(4, i2, y6aVar.T0.e.documentId));
                }
                y6aVar.i0.invalidate();
                y6aVar.l();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void l(float f) {
    }
}
