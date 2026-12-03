package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class n5a implements cc9 {
    public final int a;
    public final Context b;
    public final rtb c;
    public final Integer d;
    public final x6a e;

    public n5a(x6a x6aVar, int i, Context context, rtb rtbVar, Integer num) {
        this.e = x6aVar;
        this.a = i;
        this.b = context;
        this.c = rtbVar;
        this.d = num;
    }

    @Override
    public final void g() {
        x6a x6aVar = this.e;
        if (x6aVar.T0 != null) {
            x6aVar.U0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(x6aVar.V0, 0.0f);
            ofFloat.addUpdateListener(new o89(this, (byte) 21));
            ofFloat.addListener(new qb9(this, (byte) 8));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(j63.f);
            ofFloat.start();
        }
    }

    @Override
    public final boolean mo17h(float f, float f2, int i, View view) {
        x6a x6aVar = this.e;
        int i2 = x6aVar.W;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && x6aVar.i1 && (view instanceof g6a)) {
            if (i3 != 1 && i3 != 8) {
                g6a g6aVar = (g6a) view;
                if (g6aVar.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = g6aVar.w;
                    m5a m5aVar = new m5a(this, this.b, x6aVar.V1, x6aVar, g6aVar, this.c, view, tL_starGiftUnique);
                    x6aVar.Y0 = m5aVar;
                    m5aVar.show();
                    try {
                        view.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    return true;
                }
            } else {
                x6aVar.k();
                try {
                    x6aVar.performHapticFeedback(0);
                } catch (Exception unused2) {
                }
                g6a g6aVar2 = (g6a) view;
                if (!g6aVar2.s && !xgc.h(i2).p()) {
                    om omVar = g6aVar2.e;
                    TLRPC.Document document = omVar.document;
                    if (document == null) {
                        document = dm.e(i2, omVar.documentId);
                    }
                    x6aVar.o(g6aVar2, Long.valueOf(g6aVar2.e.documentId), document, g6aVar2.w, null);
                    return true;
                }
                x6aVar.T0 = g6aVar2;
                x6aVar.V0 = 0.0f;
                x6aVar.U0 = false;
                if (g6aVar2.s) {
                    x6a.c(x6aVar, null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gw6.d0(i2).r.get(x6aVar.T0.y.f);
                    if (tL_availableReaction != null) {
                        x6aVar.W0.Z(cr5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", x6aVar.T0.y, 0);
                    }
                } else {
                    x6a.c(x6aVar, new dm(4, i2, x6aVar.T0.e.documentId));
                }
                x6aVar.i0.invalidate();
                x6aVar.l();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void l(float f) {
    }
}
