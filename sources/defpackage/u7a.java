package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class u7a implements pe9 {
    public final int a;
    public final Context b;
    public final ewb c;
    public final Integer d;
    public final e9a e;

    public u7a(e9a e9aVar, int i, Context context, ewb ewbVar, Integer num) {
        this.e = e9aVar;
        this.a = i;
        this.b = context;
        this.c = ewbVar;
        this.d = num;
    }

    @Override
    public final boolean mo14c(float f, float f2, int i, View view) {
        e9a e9aVar = this.e;
        int i2 = e9aVar.W;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && e9aVar.i1 && (view instanceof n8a)) {
            if (i3 != 1 && i3 != 8) {
                n8a n8aVar = (n8a) view;
                if (n8aVar.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = n8aVar.w;
                    t7a t7aVar = new t7a(this, this.b, e9aVar.V1, e9aVar, n8aVar, this.c, view, tL_starGiftUnique);
                    e9aVar.Y0 = t7aVar;
                    t7aVar.show();
                    try {
                        view.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    return true;
                }
            } else {
                e9aVar.k();
                try {
                    e9aVar.performHapticFeedback(0);
                } catch (Exception unused2) {
                }
                n8a n8aVar2 = (n8a) view;
                if (!n8aVar2.s && !djc.h(i2).p()) {
                    an anVar = n8aVar2.e;
                    TLRPC.Document document = anVar.document;
                    if (document == null) {
                        document = pm.e(i2, anVar.documentId);
                    }
                    e9aVar.o(n8aVar2, Long.valueOf(n8aVar2.e.documentId), document, n8aVar2.w, null);
                    return true;
                }
                e9aVar.T0 = n8aVar2;
                e9aVar.V0 = 0.0f;
                e9aVar.U0 = false;
                if (n8aVar2.s) {
                    e9aVar.setBigReactionAnimatedEmoji(null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) rx6.d0(i2).r.get(e9aVar.T0.y.f);
                    if (tL_availableReaction != null) {
                        e9aVar.W0.Z(vs5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", e9aVar.T0.y, 0);
                    }
                } else {
                    e9aVar.setBigReactionAnimatedEmoji(new pm(4, i2, e9aVar.T0.e.documentId));
                }
                e9aVar.i0.invalidate();
                e9aVar.l();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void g() {
        e9a e9aVar = this.e;
        if (e9aVar.T0 != null) {
            e9aVar.U0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(e9aVar.V0, 0.0f);
            ofFloat.addUpdateListener(new e39(this, (byte) 27));
            ofFloat.addListener(new w29(this, (byte) 14));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(r63.f);
            ofFloat.start();
        }
    }

    @Override
    public final void n(float f) {
    }
}
